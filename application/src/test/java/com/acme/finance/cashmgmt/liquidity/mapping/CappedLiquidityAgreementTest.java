package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementTest {
    @Test
    void startsInOpen() {
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("code-504", "name-261");
        assertEquals(CappedLiquidityAgreementStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("code-504", "name-261");
        try {
            item.moveTo(CappedLiquidityAgreementStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedLiquidityAgreementStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("code-504", "name-261");
        item.setStatus(CappedLiquidityAgreementStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedLiquidityAgreementStatus.OPEN), "move");
    }
}
