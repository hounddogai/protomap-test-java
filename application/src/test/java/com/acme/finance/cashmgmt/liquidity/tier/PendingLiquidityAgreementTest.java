package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLiquidityAgreementTest {
    @Test
    void startsInOpen() {
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("code-128", "title-684");
        assertEquals(PendingLiquidityAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("code-128", "title-684");
        try {
            item.moveTo(PendingLiquidityAgreementStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingLiquidityAgreementStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("code-128", "title-684");
        item.setStatus(PendingLiquidityAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingLiquidityAgreementStatus.OPEN), "move");
    }
}
