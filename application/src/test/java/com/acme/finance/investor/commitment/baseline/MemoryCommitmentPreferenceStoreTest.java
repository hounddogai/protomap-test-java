package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentPreferenceStore store = CommitmentPreferenceStores.newMemoryCommitmentPreferenceStore();
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("code-218", "title-622");
        store.save(item);
        CommitmentPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
