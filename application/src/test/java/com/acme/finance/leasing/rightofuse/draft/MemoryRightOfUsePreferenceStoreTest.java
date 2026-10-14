package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUsePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUsePreferenceStore store = RightOfUsePreferenceStores.newMemoryRightOfUsePreferenceStore();
        RightOfUsePreference item = RightOfUsePreferences.newRightOfUsePreference("code-406", "name-603");
        store.save(item);
        RightOfUsePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
