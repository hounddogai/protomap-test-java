package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseBaselineStore store = RightOfUseBaselineStores.newMemoryRightOfUseBaselineStore();
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("code-832", "name-854");
        store.save(item);
        RightOfUseBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
