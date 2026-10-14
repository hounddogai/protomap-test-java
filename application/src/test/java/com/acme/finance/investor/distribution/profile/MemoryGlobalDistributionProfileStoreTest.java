package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalDistributionProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalDistributionProfileStore store = GlobalDistributionProfileStores.newMemoryGlobalDistributionProfileStore();
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("code-168", "title-672");
        store.save(item);
        GlobalDistributionProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
