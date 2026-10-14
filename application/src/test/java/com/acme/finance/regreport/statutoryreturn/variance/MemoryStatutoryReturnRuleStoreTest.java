package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnRuleStore store = StatutoryReturnRuleStores.newMemoryStatutoryReturnRuleStore();
        StatutoryReturnRule item = StatutoryReturnRules.newStatutoryReturnRule("code-546", "name-299");
        store.save(item);
        StatutoryReturnRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
