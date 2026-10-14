package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRuleTest {
    @Test
    void startsInCreated() {
        LeaseRule item = LeaseRules.newLeaseRule("code-88", "name-622");
        assertEquals(LeaseRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LeaseRule item = LeaseRules.newLeaseRule("code-88", "name-622");
        try {
            item.moveTo(LeaseRuleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseRuleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LeaseRule item = LeaseRules.newLeaseRule("code-88", "name-622");
        item.setStatus(LeaseRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseRuleStatus.CREATED), "move");
    }
}
