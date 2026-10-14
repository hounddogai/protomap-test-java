package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCashPositionTemplateStores {
    private SeasonalCashPositionTemplateStores() {}

    public static SeasonalCashPositionTemplateStore newMemorySeasonalCashPositionTemplateStore() {
        return new MemorySeasonalCashPositionTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCashPositionTemplateStore newCachedSeasonalCashPositionTemplateStore(SeasonalCashPositionTemplateStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCashPositionTemplateStore(
                inner,
                Caches.<SeasonalCashPositionTemplate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCashPositionTemplate> findSeasonalCashPositionTemplates(SeasonalCashPositionTemplateStore store, SeasonalCashPositionTemplateQuery query) {
        return query.apply(store.list());
    }
}
