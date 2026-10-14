package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioLedgerStore store = ScenarioLedgerStores.newMemoryScenarioLedgerStore();
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("code-124", "title-374");
        store.save(item);
        ScenarioLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
