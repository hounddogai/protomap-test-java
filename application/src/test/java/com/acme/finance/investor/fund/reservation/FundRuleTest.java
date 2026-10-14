package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundRuleTest {
    @Test
    void startsInPlanned() {
        FundRule item = FundRules.newFundRule("code-736", "name-691");
        assertEquals(FundRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FundRule item = FundRules.newFundRule("code-736", "name-691");
        try {
            item.moveTo(FundRuleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundRuleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundRule item = FundRules.newFundRule("code-736", "name-691");
        item.setStatus(FundRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundRuleStatus.PLANNED), "move");
    }
}
