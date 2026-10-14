package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineTargetTest {
    @Test
    void startsInNew() {
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("code-416", "title-82");
        assertEquals(CreditLineTargetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("code-416", "title-82");
        try {
            item.moveTo(CreditLineTargetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineTargetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("code-416", "title-82");
        item.setStatus(CreditLineTargetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineTargetStatus.NEW), "move");
    }
}
