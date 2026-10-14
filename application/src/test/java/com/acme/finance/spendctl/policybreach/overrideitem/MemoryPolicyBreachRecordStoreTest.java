package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachRecordStore store = PolicyBreachRecordStores.newMemoryPolicyBreachRecordStore();
        PolicyBreachRecord item = PolicyBreachRecords.newPolicyBreachRecord("code-996", "label-301");
        store.save(item);
        PolicyBreachRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
