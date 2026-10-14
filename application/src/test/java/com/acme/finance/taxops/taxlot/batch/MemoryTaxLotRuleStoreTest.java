package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotRuleStore store = TaxLotRuleStores.newMemoryTaxLotRuleStore();
        TaxLotRule item = TaxLotRules.newTaxLotRule("code-689", "name-34");
        store.save(item);
        TaxLotRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
