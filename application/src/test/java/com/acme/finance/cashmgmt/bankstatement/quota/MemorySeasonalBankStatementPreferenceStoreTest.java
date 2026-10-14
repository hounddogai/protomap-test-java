package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalBankStatementPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalBankStatementPreferenceStore store = SeasonalBankStatementPreferenceStores.newMemorySeasonalBankStatementPreferenceStore();
        SeasonalBankStatementPreference item = SeasonalBankStatementPreferences.newSeasonalBankStatementPreference("code-925", "title-191");
        store.save(item);
        SeasonalBankStatementPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
