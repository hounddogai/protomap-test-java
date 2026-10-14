package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingWindowTest {
    @Test
    void startsInOpen() {
        RollingFilingWindow item = RollingFilingWindows.newRollingFilingWindow("code-826", "name-178");
        assertEquals(RollingFilingWindowStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RollingFilingWindow item = RollingFilingWindows.newRollingFilingWindow("code-826", "name-178");
        try {
            item.moveTo(RollingFilingWindowStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFilingWindowStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingFilingWindow item = RollingFilingWindows.newRollingFilingWindow("code-826", "name-178");
        item.setStatus(RollingFilingWindowStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFilingWindowStatus.OPEN), "move");
    }
}
