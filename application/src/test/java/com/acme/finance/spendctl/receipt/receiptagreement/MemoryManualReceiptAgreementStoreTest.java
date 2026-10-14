package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualReceiptAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualReceiptAgreementStore store = ManualReceiptAgreementStores.newMemoryManualReceiptAgreementStore();
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("code-505", "label-870");
        store.save(item);
        ManualReceiptAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
