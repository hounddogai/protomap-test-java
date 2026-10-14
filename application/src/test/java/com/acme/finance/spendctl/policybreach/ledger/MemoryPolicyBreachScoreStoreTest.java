package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachScoreStore store = PolicyBreachScoreStores.newMemoryPolicyBreachScoreStore();
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("code-94", "name-291");
        store.save(item);
        PolicyBreachScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
