package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementScheduleStore store = BankStatementScheduleStores.newMemoryBankStatementScheduleStore();
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("code-126", "name-169");
        store.save(item);
        BankStatementSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
