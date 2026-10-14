package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCapitalCallTemplateStores {
    private SeasonalCapitalCallTemplateStores() {}

    public static SeasonalCapitalCallTemplateStore newMemorySeasonalCapitalCallTemplateStore() {
        return new MemorySeasonalCapitalCallTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCapitalCallTemplateStore newCachedSeasonalCapitalCallTemplateStore(SeasonalCapitalCallTemplateStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCapitalCallTemplateStore(
                inner,
                Caches.<SeasonalCapitalCallTemplate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCapitalCallTemplate> findSeasonalCapitalCallTemplates(SeasonalCapitalCallTemplateStore store, SeasonalCapitalCallTemplateQuery query) {
        return query.apply(store.list());
    }
}
