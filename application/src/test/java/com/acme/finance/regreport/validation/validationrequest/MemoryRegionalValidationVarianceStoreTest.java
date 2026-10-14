package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalValidationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalValidationVarianceStore store = RegionalValidationVarianceStores.newMemoryRegionalValidationVarianceStore();
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("code-531", "name-457");
        store.save(item);
        RegionalValidationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
