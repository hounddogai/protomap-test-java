package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodClosePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodClosePolicyStore store = PeriodClosePolicyStores.newMemoryPeriodClosePolicyStore();
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("code-441", "label-61");
        store.save(item);
        PeriodClosePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
