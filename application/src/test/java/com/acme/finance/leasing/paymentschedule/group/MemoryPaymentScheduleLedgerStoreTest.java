package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleLedgerStore store = PaymentScheduleLedgerStores.newMemoryPaymentScheduleLedgerStore();
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("code-824", "name-285");
        store.save(item);
        PaymentScheduleLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
