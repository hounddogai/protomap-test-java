package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralPreferenceStore store = DeferralPreferenceStores.newMemoryDeferralPreferenceStore();
        DeferralPreference item = DeferralPreferences.newDeferralPreference("code-914", "label-387");
        store.save(item);
        DeferralPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
