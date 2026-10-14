package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalRightOfUseRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalRightOfUseRequestStore store = GlobalRightOfUseRequestStores.newMemoryGlobalRightOfUseRequestStore();
        GlobalRightOfUseRequest item = GlobalRightOfUseRequests.newGlobalRightOfUseRequest("code-972", "label-421");
        store.save(item);
        GlobalRightOfUseRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
