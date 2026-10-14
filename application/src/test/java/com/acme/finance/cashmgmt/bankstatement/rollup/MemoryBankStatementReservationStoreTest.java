package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementReservationStore store = BankStatementReservationStores.newMemoryBankStatementReservationStore();
        BankStatementReservation item = BankStatementReservations.newBankStatementReservation("code-106", "title-575");
        store.save(item);
        BankStatementReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
