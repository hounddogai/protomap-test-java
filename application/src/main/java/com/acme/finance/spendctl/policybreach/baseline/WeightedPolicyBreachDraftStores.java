package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPolicyBreachDraftStores {
    private WeightedPolicyBreachDraftStores() {}

    public static WeightedPolicyBreachDraftStore newMemoryWeightedPolicyBreachDraftStore() {
        return new MemoryWeightedPolicyBreachDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPolicyBreachDraftStore newCachedWeightedPolicyBreachDraftStore(WeightedPolicyBreachDraftStore inner, int ttl, Clock clock) {
        return new CachedWeightedPolicyBreachDraftStore(
                inner,
                Caches.<WeightedPolicyBreachDraft>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPolicyBreachDraft> findWeightedPolicyBreachDrafts(WeightedPolicyBreachDraftStore store, WeightedPolicyBreachDraftQuery query) {
        return query.apply(store.list());
    }
}
