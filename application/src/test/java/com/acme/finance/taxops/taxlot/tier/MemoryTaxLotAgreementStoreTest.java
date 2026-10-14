package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotAgreementStore store = TaxLotAgreementStores.newMemoryTaxLotAgreementStore();
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("code-450", "label-620");
        store.save(item);
        TaxLotAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
