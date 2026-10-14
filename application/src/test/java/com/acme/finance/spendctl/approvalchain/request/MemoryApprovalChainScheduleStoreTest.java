package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainScheduleStore store = ApprovalChainScheduleStores.newMemoryApprovalChainScheduleStore();
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("code-193", "title-103");
        store.save(item);
        ApprovalChainSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
