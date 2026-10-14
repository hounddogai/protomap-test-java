package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedRemeasurementLedgerStores {
    private WeightedRemeasurementLedgerStores() {}

    public static WeightedRemeasurementLedgerStore newMemoryWeightedRemeasurementLedgerStore() {
        return new MemoryWeightedRemeasurementLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedRemeasurementLedgerStore newCachedWeightedRemeasurementLedgerStore(WeightedRemeasurementLedgerStore inner, int ttl, Clock clock) {
        return new CachedWeightedRemeasurementLedgerStore(
                inner,
                Caches.<WeightedRemeasurementLedger>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedRemeasurementLedger> findWeightedRemeasurementLedgers(WeightedRemeasurementLedgerStore store, WeightedRemeasurementLedgerQuery query) {
        return query.apply(store.list());
    }
}
