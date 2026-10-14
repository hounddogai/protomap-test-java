package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedWithholdingAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedWithholdingAgreementStore store = WeightedWithholdingAgreementStores.newMemoryWeightedWithholdingAgreementStore();
        WeightedWithholdingAgreement item = WeightedWithholdingAgreements.newWeightedWithholdingAgreement("code-14", "label-662");
        store.save(item);
        WeightedWithholdingAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
