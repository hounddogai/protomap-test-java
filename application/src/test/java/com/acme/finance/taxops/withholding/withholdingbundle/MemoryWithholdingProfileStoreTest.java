package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingProfileStore store = WithholdingProfileStores.newMemoryWithholdingProfileStore();
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("code-30", "title-113");
        store.save(item);
        WithholdingProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
