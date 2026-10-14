package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveJournalQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveJournalQuotaStore store = AdaptiveJournalQuotaStores.newMemoryAdaptiveJournalQuotaStore();
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("code-681", "label-341");
        store.save(item);
        AdaptiveJournalQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
