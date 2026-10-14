package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitTargetTest {
    @Test
    void startsInDraft() {
        PrimarySpendLimitTarget item = PrimarySpendLimitTargets.newPrimarySpendLimitTarget("code-375", "title-134");
        assertEquals(PrimarySpendLimitTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        PrimarySpendLimitTarget item = PrimarySpendLimitTargets.newPrimarySpendLimitTarget("code-375", "title-134");
        try {
            item.moveTo(PrimarySpendLimitTargetStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySpendLimitTargetStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimarySpendLimitTarget item = PrimarySpendLimitTargets.newPrimarySpendLimitTarget("code-375", "title-134");
        item.setStatus(PrimarySpendLimitTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySpendLimitTargetStatus.DRAFT), "move");
    }
}
