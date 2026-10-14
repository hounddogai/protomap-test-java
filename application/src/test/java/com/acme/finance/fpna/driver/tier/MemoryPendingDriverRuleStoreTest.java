package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingDriverRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingDriverRuleStore store = PendingDriverRuleStores.newMemoryPendingDriverRuleStore();
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("code-313", "label-206");
        store.save(item);
        PendingDriverRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
