package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictRenewalPolicyTest {
    @Test
    void startsInDraft() {
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("code-168", "title-214");
        assertEquals(StrictRenewalPolicyStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("code-168", "title-214");
        try {
            item.moveTo(StrictRenewalPolicyStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictRenewalPolicyStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("code-168", "title-214");
        item.setStatus(StrictRenewalPolicyStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictRenewalPolicyStatus.DRAFT), "move");
    }
}
