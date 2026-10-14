package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptivePurchaseCardExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptivePurchaseCardExceptionStore store = AdaptivePurchaseCardExceptionStores.newMemoryAdaptivePurchaseCardExceptionStore();
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("code-682", "name-94");
        store.save(item);
        AdaptivePurchaseCardException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
