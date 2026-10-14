package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedTemplateBaselineStores {
    private WeightedTemplateBaselineStores() {}

    public static WeightedTemplateBaselineStore newMemoryWeightedTemplateBaselineStore() {
        return new MemoryWeightedTemplateBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedTemplateBaselineStore newCachedWeightedTemplateBaselineStore(WeightedTemplateBaselineStore inner, int ttl, Clock clock) {
        return new CachedWeightedTemplateBaselineStore(
                inner,
                Caches.<WeightedTemplateBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedTemplateBaseline> findWeightedTemplateBaselines(WeightedTemplateBaselineStore store, WeightedTemplateBaselineQuery query) {
        return query.apply(store.list());
    }
}
