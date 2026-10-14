package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityAgreementTest {
    @Test
    void startsInIdle() {
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("code-75", "label-563");
        assertEquals(LiquidityAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("code-75", "label-563");
        try {
            item.moveTo(LiquidityAgreementStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityAgreementStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("code-75", "label-563");
        item.setStatus(LiquidityAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityAgreementStatus.IDLE), "move");
    }
}
