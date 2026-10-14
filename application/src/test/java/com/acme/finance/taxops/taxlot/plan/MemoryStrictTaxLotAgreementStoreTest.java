package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictTaxLotAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictTaxLotAgreementStore store = StrictTaxLotAgreementStores.newMemoryStrictTaxLotAgreementStore();
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("code-857", "title-917");
        store.save(item);
        StrictTaxLotAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
