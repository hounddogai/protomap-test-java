package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractScoreStore store = ContractScoreStores.newMemoryContractScoreStore();
        ContractScore item = ContractScores.newContractScore("code-138", "name-452");
        store.save(item);
        ContractScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
