package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractOverrideStore store = ContractOverrideStores.newMemoryContractOverrideStore();
        ContractOverride item = ContractOverrides.newContractOverride("code-88", "name-976");
        store.save(item);
        ContractOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
