package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRightOfUseAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRightOfUseAuditStore store = ManualRightOfUseAuditStores.newMemoryManualRightOfUseAuditStore();
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("code-519", "label-21");
        store.save(item);
        ManualRightOfUseAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
