package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedValidationTemplateStores {
    private WeightedValidationTemplateStores() {}

    public static WeightedValidationTemplateStore newMemoryWeightedValidationTemplateStore() {
        return new MemoryWeightedValidationTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedValidationTemplateStore newCachedWeightedValidationTemplateStore(WeightedValidationTemplateStore inner, int ttl, Clock clock) {
        return new CachedWeightedValidationTemplateStore(
                inner,
                Caches.<WeightedValidationTemplate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedValidationTemplate> findWeightedValidationTemplates(WeightedValidationTemplateStore store, WeightedValidationTemplateQuery query) {
        return query.apply(store.list());
    }
}
