package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleBatchStore store = PaymentScheduleBatchStores.newMemoryPaymentScheduleBatchStore();
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("code-783", "name-762");
        store.save(item);
        PaymentScheduleBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
