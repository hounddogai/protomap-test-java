package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedJournalPreferenceStores {
    private WeightedJournalPreferenceStores() {}

    public static WeightedJournalPreferenceStore newMemoryWeightedJournalPreferenceStore() {
        return new MemoryWeightedJournalPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedJournalPreferenceStore newCachedWeightedJournalPreferenceStore(WeightedJournalPreferenceStore inner, int ttl, Clock clock) {
        return new CachedWeightedJournalPreferenceStore(
                inner,
                Caches.<WeightedJournalPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedJournalPreference> findWeightedJournalPreferences(WeightedJournalPreferenceStore store, WeightedJournalPreferenceQuery query) {
        return query.apply(store.list());
    }
}
