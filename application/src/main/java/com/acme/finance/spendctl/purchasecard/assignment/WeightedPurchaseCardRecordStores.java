package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPurchaseCardRecordStores {
    private WeightedPurchaseCardRecordStores() {}

    public static WeightedPurchaseCardRecordStore newMemoryWeightedPurchaseCardRecordStore() {
        return new MemoryWeightedPurchaseCardRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPurchaseCardRecordStore newCachedWeightedPurchaseCardRecordStore(WeightedPurchaseCardRecordStore inner, int ttl, Clock clock) {
        return new CachedWeightedPurchaseCardRecordStore(
                inner,
                Caches.<WeightedPurchaseCardRecord>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPurchaseCardRecord> findWeightedPurchaseCardRecords(WeightedPurchaseCardRecordStore store, WeightedPurchaseCardRecordQuery query) {
        return query.apply(store.list());
    }
}
