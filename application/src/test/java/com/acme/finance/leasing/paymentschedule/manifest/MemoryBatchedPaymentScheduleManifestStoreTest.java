package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPaymentScheduleManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPaymentScheduleManifestStore store = BatchedPaymentScheduleManifestStores.newMemoryBatchedPaymentScheduleManifestStore();
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("code-25", "title-315");
        store.save(item);
        BatchedPaymentScheduleManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
