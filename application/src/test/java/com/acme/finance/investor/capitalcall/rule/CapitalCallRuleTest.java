package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallRuleTest {
    @Test
    void startsInProposed() {
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("code-526", "label-100");
        assertEquals(CapitalCallRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("code-526", "label-100");
        try {
            item.moveTo(CapitalCallRuleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallRuleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("code-526", "label-100");
        item.setStatus(CapitalCallRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallRuleStatus.PROPOSED), "move");
    }
}
