package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalStatutoryReturnTargetTest {
    @Test
    void startsInDraft() {
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("code-711", "label-822");
        assertEquals(RegionalStatutoryReturnTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("code-711", "label-822");
        try {
            item.moveTo(RegionalStatutoryReturnTargetStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalStatutoryReturnTargetStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("code-711", "label-822");
        item.setStatus(RegionalStatutoryReturnTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalStatutoryReturnTargetStatus.DRAFT), "move");
    }
}
