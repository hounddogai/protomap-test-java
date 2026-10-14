package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBillingPolicyTest {
    @Test
    void startsInCreated() {
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("code-728", "title-37");
        assertEquals(ManualBillingPolicyStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("code-728", "title-37");
        try {
            item.moveTo(ManualBillingPolicyStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualBillingPolicyStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualBillingPolicy item = ManualBillingPolicies.newManualBillingPolicy("code-728", "title-37");
        item.setStatus(ManualBillingPolicyStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualBillingPolicyStatus.CREATED), "move");
    }
}
