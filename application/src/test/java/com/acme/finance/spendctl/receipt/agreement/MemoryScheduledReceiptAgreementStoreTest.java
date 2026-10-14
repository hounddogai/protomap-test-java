package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledReceiptAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledReceiptAgreementStore store = ScheduledReceiptAgreementStores.newMemoryScheduledReceiptAgreementStore();
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("code-975", "name-143");
        store.save(item);
        ScheduledReceiptAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
