package me.tongfei.progressbar;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Regression test for trimming strings that contain (and especially end with)
 * ANSI escape sequences, e.g. colored task names / messages.
 */
@ExtendWith(StreamSetupExtension.class)
public class AnsiTrimDisplayTest {

    private static final String ESC = "\033";

    @Test
    void trimStringEndingWithAnsiEscapeDoesNotCrash() {
        // Red "AB" followed by a reset sequence at the very end.
        // Visible width is 2, so trimming to a larger width must return the
        // whole string unchanged rather than throwing StringIndexOutOfBoundsException.
        String s = ESC + "[31mAB" + ESC + "[0m";
        assertEquals(s, StringDisplayUtils.trimDisplayLength(s, 10));
    }

    @Test
    void trimCountsVisibleWidthIgnoringAnsi() {
        // "AB" wrapped in color codes: visible width 2, so trimming to width 1
        // keeps the leading escape + the first visible char.
        String s = ESC + "[31mAB" + ESC + "[0m";
        assertEquals(ESC + "[31mA", StringDisplayUtils.trimDisplayLength(s, 1));
    }
}
