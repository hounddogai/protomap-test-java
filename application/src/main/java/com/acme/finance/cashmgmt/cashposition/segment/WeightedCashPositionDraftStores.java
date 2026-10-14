package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCashPositionDraftStores {
    private WeightedCashPositionDraftStores() {}

    public static WeightedCashPositionDraftStore newMemoryWeightedCashPositionDraftStore() {
        return new MemoryWeightedCashPositionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCashPositionDraftStore newCachedWeightedCashPositionDraftStore(WeightedCashPositionDraftStore inner, int ttl, Clock clock) {
        return new CachedWeightedCashPositionDraftStore(
                inner,
                Caches.<WeightedCashPositionDraft>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCashPositionDraft> findWeightedCashPositionDrafts(WeightedCashPositionDraftStore store, WeightedCashPositionDraftQuery query) {
        return query.apply(store.list());
    }
}
