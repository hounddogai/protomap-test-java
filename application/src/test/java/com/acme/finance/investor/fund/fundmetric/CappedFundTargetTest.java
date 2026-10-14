package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedFundTargetTest {
    @Test
    void startsInDraft() {
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("code-654", "title-628");
        assertEquals(CappedFundTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("code-654", "title-628");
        try {
            item.moveTo(CappedFundTargetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedFundTargetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("code-654", "title-628");
        item.setStatus(CappedFundTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedFundTargetStatus.DRAFT), "move");
    }
}
