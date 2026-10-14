package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitTargetTest {
    @Test
    void startsInDraft() {
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("code-704", "label-151");
        assertEquals(SpendLimitTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("code-704", "label-151");
        try {
            item.moveTo(SpendLimitTargetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitTargetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("code-704", "label-151");
        item.setStatus(SpendLimitTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitTargetStatus.DRAFT), "move");
    }
}
