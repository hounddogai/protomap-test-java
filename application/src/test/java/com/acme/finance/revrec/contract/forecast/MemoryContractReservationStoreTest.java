package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractReservationStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractReservationStore store = ContractReservationStores.newMemoryContractReservationStore();
        ContractReservation item = ContractReservations.newContractReservation("code-526", "title-871");
        store.save(item);
        ContractReservation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
