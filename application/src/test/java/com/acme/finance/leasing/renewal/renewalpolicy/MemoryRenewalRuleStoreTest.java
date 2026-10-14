package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalRuleStore store = RenewalRuleStores.newMemoryRenewalRuleStore();
        RenewalRule item = RenewalRules.newRenewalRule("code-14", "name-180");
        store.save(item);
        RenewalRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
