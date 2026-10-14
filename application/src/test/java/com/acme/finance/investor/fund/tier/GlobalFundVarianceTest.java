package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFundVarianceTest {
    @Test
    void startsInProposed() {
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("code-341", "name-560");
        assertEquals(GlobalFundVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("code-341", "name-560");
        try {
            item.moveTo(GlobalFundVarianceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFundVarianceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("code-341", "name-560");
        item.setStatus(GlobalFundVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFundVarianceStatus.PROPOSED), "move");
    }
}
