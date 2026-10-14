package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyScheduleManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyScheduleManifestStore store = LegacyScheduleManifestStores.newMemoryLegacyScheduleManifestStore();
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("code-602", "name-901");
        store.save(item);
        LegacyScheduleManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
