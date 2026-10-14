package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingProfileStore store = FilingProfileStores.newMemoryFilingProfileStore();
        FilingProfile item = FilingProfiles.newFilingProfile("code-139", "name-969");
        store.save(item);
        FilingProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
