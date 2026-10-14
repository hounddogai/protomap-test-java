package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRightOfUseRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRightOfUseRecordStore store = RollingRightOfUseRecordStores.newMemoryRollingRightOfUseRecordStore();
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("code-125", "title-846");
        store.save(item);
        RollingRightOfUseRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
