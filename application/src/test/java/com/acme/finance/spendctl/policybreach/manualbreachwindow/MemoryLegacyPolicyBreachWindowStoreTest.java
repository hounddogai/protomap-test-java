package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPolicyBreachWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPolicyBreachWindowStore store = LegacyPolicyBreachWindowStores.newMemoryLegacyPolicyBreachWindowStore();
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("code-536", "name-374");
        store.save(item);
        LegacyPolicyBreachWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
