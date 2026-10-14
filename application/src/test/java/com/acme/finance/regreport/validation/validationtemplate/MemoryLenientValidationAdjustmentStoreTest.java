package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientValidationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientValidationAdjustmentStore store = LenientValidationAdjustmentStores.newMemoryLenientValidationAdjustmentStore();
        LenientValidationAdjustment item = LenientValidationAdjustments.newLenientValidationAdjustment("code-159", "name-421");
        store.save(item);
        LenientValidationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
