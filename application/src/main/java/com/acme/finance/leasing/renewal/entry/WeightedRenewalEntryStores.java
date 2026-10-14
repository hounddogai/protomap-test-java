package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRenewalEntryStores {
    private WeightedRenewalEntryStores() {}

    public static WeightedRenewalEntryStore newMemoryWeightedRenewalEntryStore() {
        return new MemoryWeightedRenewalEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRenewalEntryStore newCachedWeightedRenewalEntryStore(WeightedRenewalEntryStore inner, int ttl, Clock clock) {
        return new CachedWeightedRenewalEntryStore(
                inner,
                Caches.<WeightedRenewalEntry>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRenewalEntry> findWeightedRenewalEntries(WeightedRenewalEntryStore store, WeightedRenewalEntryQuery query) {
        return query.apply(store.list());
    }
}
