package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledCreditLineManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledCreditLineManifestStore store = ScheduledCreditLineManifestStores.newMemoryScheduledCreditLineManifestStore();
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("code-820", "label-844");
        store.save(item);
        ScheduledCreditLineManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
