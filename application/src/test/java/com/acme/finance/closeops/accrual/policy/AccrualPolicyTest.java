package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualPolicyTest {
    @Test
    void startsInCreated() {
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("code-155", "title-33");
        assertEquals(AccrualPolicyStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("code-155", "title-33");
        try {
            item.moveTo(AccrualPolicyStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualPolicyStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("code-155", "title-33");
        item.setStatus(AccrualPolicyStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualPolicyStatus.CREATED), "move");
    }
}
