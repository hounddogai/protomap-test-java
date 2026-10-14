package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationGroupStore store = AmortizationGroupStores.newMemoryAmortizationGroupStore();
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("code-206", "title-917");
        store.save(item);
        AmortizationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
