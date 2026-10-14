package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPaymentScheduleBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPaymentScheduleBatchStore store = BatchedPaymentScheduleBatchStores.newMemoryBatchedPaymentScheduleBatchStore();
        BatchedPaymentScheduleBatch item = BatchedPaymentScheduleBatches.newBatchedPaymentScheduleBatch("code-623", "name-591");
        store.save(item);
        BatchedPaymentScheduleBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
