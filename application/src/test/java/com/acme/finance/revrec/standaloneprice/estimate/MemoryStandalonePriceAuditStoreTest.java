package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceAuditStore store = StandalonePriceAuditStores.newMemoryStandalonePriceAuditStore();
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("code-600", "title-700");
        store.save(item);
        StandalonePriceAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
