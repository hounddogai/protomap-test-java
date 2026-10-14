package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptAgreementStore store = ReceiptAgreementStores.newMemoryReceiptAgreementStore();
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("code-39", "title-940");
        store.save(item);
        ReceiptAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
