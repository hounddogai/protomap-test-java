package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPolicyBreachRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPolicyBreachRecordStore store = ManualPolicyBreachRecordStores.newMemoryManualPolicyBreachRecordStore();
        ManualPolicyBreachRecord item = ManualPolicyBreachRecords.newManualPolicyBreachRecord("code-475", "name-741");
        store.save(item);
        ManualPolicyBreachRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
