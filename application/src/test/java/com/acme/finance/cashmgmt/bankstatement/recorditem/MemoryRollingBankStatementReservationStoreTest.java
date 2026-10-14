package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingBankStatementReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingBankStatementReservationStore store = RollingBankStatementReservationStores.newMemoryRollingBankStatementReservationStore();
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("code-488", "name-513");
        store.save(item);
        RollingBankStatementReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
