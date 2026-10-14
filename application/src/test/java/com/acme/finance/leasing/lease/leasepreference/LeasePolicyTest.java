package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePolicyTest {
    @Test
    void startsInRequested() {
        LeasePolicy item = LeasePolicies.newLeasePolicy("code-478", "name-597");
        assertEquals(LeasePolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LeasePolicy item = LeasePolicies.newLeasePolicy("code-478", "name-597");
        try {
            item.moveTo(LeasePolicyStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeasePolicyStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LeasePolicy item = LeasePolicies.newLeasePolicy("code-478", "name-597");
        item.setStatus(LeasePolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeasePolicyStatus.REQUESTED), "move");
    }
}
