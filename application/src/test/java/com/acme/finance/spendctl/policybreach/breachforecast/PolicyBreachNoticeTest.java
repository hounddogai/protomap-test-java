package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachNoticeTest {
    @Test
    void startsInProposed() {
        PolicyBreachNotice item = PolicyBreachNotices.newPolicyBreachNotice("code-391", "title-620");
        assertEquals(PolicyBreachNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PolicyBreachNotice item = PolicyBreachNotices.newPolicyBreachNotice("code-391", "title-620");
        try {
            item.moveTo(PolicyBreachNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PolicyBreachNotice item = PolicyBreachNotices.newPolicyBreachNotice("code-391", "title-620");
        item.setStatus(PolicyBreachNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachNoticeStatus.PROPOSED), "move");
    }
}
