package com.acme.finance.credit.rating.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingAuditStore store = RatingAuditStores.newMemoryRatingAuditStore();
        RatingAudit item = RatingAudits.newRatingAudit("code-14", "title-938");
        store.save(item);
        RatingAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
