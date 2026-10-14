package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalSubmissionTierStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalSubmissionTierStore store = RegionalSubmissionTierStores.newMemoryRegionalSubmissionTierStore();
        RegionalSubmissionTier item = RegionalSubmissionTiers.newRegionalSubmissionTier("code-886", "title-808");
        store.save(item);
        RegionalSubmissionTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
