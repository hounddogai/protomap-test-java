package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalProvisionBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalProvisionBaselineStore store = GlobalProvisionBaselineStores.newMemoryGlobalProvisionBaselineStore();
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("code-249", "title-466");
        store.save(item);
        GlobalProvisionBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
