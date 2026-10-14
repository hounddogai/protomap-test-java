package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseDraftTest {
    @Test
    void startsInCreated() {
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("code-811", "label-866");
        assertEquals(PeriodCloseDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("code-811", "label-866");
        try {
            item.moveTo(PeriodCloseDraftStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseDraftStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PeriodCloseDraft item = PeriodCloseDrafts.newPeriodCloseDraft("code-811", "label-866");
        item.setStatus(PeriodCloseDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseDraftStatus.CREATED), "move");
    }
}
