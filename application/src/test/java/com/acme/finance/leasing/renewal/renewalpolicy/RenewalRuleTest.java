package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalRuleTest {
    @Test
    void startsInProposed() {
        RenewalRule item = RenewalRules.newRenewalRule("code-14", "name-180");
        assertEquals(RenewalRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RenewalRule item = RenewalRules.newRenewalRule("code-14", "name-180");
        try {
            item.moveTo(RenewalRuleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalRuleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RenewalRule item = RenewalRules.newRenewalRule("code-14", "name-180");
        item.setStatus(RenewalRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalRuleStatus.PROPOSED), "move");
    }
}
