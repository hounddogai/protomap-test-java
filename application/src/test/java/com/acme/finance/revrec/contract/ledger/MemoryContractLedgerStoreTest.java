package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractLedgerStore store = ContractLedgerStores.newMemoryContractLedgerStore();
        ContractLedger item = ContractLedgers.newContractLedger("code-148", "title-323");
        store.save(item);
        ContractLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
