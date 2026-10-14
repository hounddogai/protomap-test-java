package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualStandalonePriceMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualStandalonePriceMilestoneStore store = ManualStandalonePriceMilestoneStores.newMemoryManualStandalonePriceMilestoneStore();
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("code-129", "title-917");
        store.save(item);
        ManualStandalonePriceMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
