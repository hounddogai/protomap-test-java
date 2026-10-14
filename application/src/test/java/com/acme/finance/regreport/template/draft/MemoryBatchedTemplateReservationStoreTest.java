package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedTemplateReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedTemplateReservationStore store = BatchedTemplateReservationStores.newMemoryBatchedTemplateReservationStore();
        BatchedTemplateReservation item = BatchedTemplateReservations.newBatchedTemplateReservation("code-30", "name-124");
        store.save(item);
        BatchedTemplateReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
