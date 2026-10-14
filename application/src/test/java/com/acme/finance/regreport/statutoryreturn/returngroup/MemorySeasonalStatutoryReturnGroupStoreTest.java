package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalStatutoryReturnGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalStatutoryReturnGroupStore store = SeasonalStatutoryReturnGroupStores.newMemorySeasonalStatutoryReturnGroupStore();
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("code-493", "label-110");
        store.save(item);
        SeasonalStatutoryReturnGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
