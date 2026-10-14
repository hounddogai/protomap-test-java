package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachTemplateStores {
    private LimitBreachTemplateStores() {}

    public static LimitBreachTemplateStore newMemoryLimitBreachTemplateStore() {
        return new MemoryLimitBreachTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachTemplateStore newCachedLimitBreachTemplateStore(LimitBreachTemplateStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachTemplateStore(
                inner,
                Caches.<LimitBreachTemplate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachTemplate> findLimitBreachTemplates(LimitBreachTemplateStore store, LimitBreachTemplateQuery query) {
        return query.apply(store.list());
    }
}
