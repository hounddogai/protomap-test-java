package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPolicyBreachAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPolicyBreachAssignmentStore store = LenientPolicyBreachAssignmentStores.newMemoryLenientPolicyBreachAssignmentStore();
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("code-351", "label-726");
        store.save(item);
        LenientPolicyBreachAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
