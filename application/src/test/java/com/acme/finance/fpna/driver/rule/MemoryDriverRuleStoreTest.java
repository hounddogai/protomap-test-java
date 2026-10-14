package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverRuleStore store = DriverRuleStores.newMemoryDriverRuleStore();
        DriverRule item = DriverRules.newDriverRule("code-358", "name-418");
        store.save(item);
        DriverRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
