package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavProfileTest {
    @Test
    void startsInDraft() {
        NavProfile item = NavProfiles.newNavProfile("code-654", "label-828");
        assertEquals(NavProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        NavProfile item = NavProfiles.newNavProfile("code-654", "label-828");
        try {
            item.moveTo(NavProfileStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavProfileStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        NavProfile item = NavProfiles.newNavProfile("code-654", "label-828");
        item.setStatus(NavProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavProfileStatus.DRAFT), "move");
    }
}
