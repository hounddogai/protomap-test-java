package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictWithholdingProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictWithholdingProfileStore store = StrictWithholdingProfileStores.newMemoryStrictWithholdingProfileStore();
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("code-256", "name-475");
        store.save(item);
        StrictWithholdingProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
