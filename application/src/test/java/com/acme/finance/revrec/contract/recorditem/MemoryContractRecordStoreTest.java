package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractRecordStore store = ContractRecordStores.newMemoryContractRecordStore();
        ContractRecord item = ContractRecords.newContractRecord("code-179", "label-37");
        store.save(item);
        ContractRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
