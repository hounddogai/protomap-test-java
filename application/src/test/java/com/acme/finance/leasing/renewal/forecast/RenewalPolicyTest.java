package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalPolicyTest {
    @Test
    void startsInOpen() {
        RenewalPolicy item = RenewalPolicies.newRenewalPolicy("code-11", "name-537");
        assertEquals(RenewalPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RenewalPolicy item = RenewalPolicies.newRenewalPolicy("code-11", "name-537");
        try {
            item.moveTo(RenewalPolicyStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalPolicyStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RenewalPolicy item = RenewalPolicies.newRenewalPolicy("code-11", "name-537");
        item.setStatus(RenewalPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalPolicyStatus.OPEN), "move");
    }
}
