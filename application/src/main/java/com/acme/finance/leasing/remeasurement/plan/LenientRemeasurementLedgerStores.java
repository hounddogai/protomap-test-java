package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRemeasurementLedgerStores {
    private LenientRemeasurementLedgerStores() {}

    public static LenientRemeasurementLedgerStore newMemoryLenientRemeasurementLedgerStore() {
        return new MemoryLenientRemeasurementLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRemeasurementLedgerStore newCachedLenientRemeasurementLedgerStore(LenientRemeasurementLedgerStore inner, int ttl, Clock clock) {
        return new CachedLenientRemeasurementLedgerStore(
                inner,
                Caches.<LenientRemeasurementLedger>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientRemeasurementLedger> findLenientRemeasurementLedgers(LenientRemeasurementLedgerStore store, LenientRemeasurementLedgerQuery query) {
        return query.apply(store.list());
    }
}
