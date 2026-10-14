package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractWindowStore store = ContractWindowStores.newMemoryContractWindowStore();
        ContractWindow item = ContractWindows.newContractWindow("code-294", "label-501");
        store.save(item);
        ContractWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
