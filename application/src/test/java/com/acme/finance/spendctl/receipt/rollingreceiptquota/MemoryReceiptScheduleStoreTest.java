package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptScheduleStore store = ReceiptScheduleStores.newMemoryReceiptScheduleStore();
        ReceiptSchedule item = ReceiptSchedules.newReceiptSchedule("code-917", "name-441");
        store.save(item);
        ReceiptSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
