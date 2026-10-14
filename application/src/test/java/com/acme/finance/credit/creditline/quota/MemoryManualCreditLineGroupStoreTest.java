package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCreditLineGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCreditLineGroupStore store = ManualCreditLineGroupStores.newMemoryManualCreditLineGroupStore();
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("code-656", "name-609");
        store.save(item);
        ManualCreditLineGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
