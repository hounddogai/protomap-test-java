package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingDistributionRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingDistributionRuleStore store = PendingDistributionRuleStores.newMemoryPendingDistributionRuleStore();
        PendingDistributionRule item = PendingDistributionRules.newPendingDistributionRule("code-677", "label-832");
        store.save(item);
        PendingDistributionRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
