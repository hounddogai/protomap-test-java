package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalBankStatementPreferenceStores {
    private SeasonalBankStatementPreferenceStores() {}

    public static SeasonalBankStatementPreferenceStore newMemorySeasonalBankStatementPreferenceStore() {
        return new MemorySeasonalBankStatementPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalBankStatementPreferenceStore newCachedSeasonalBankStatementPreferenceStore(SeasonalBankStatementPreferenceStore inner, int ttl, Clock clock) {
        return new CachedSeasonalBankStatementPreferenceStore(
                inner,
                Caches.<SeasonalBankStatementPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalBankStatementPreference> findSeasonalBankStatementPreferences(SeasonalBankStatementPreferenceStore store, SeasonalBankStatementPreferenceQuery query) {
        return query.apply(store.list());
    }
}
