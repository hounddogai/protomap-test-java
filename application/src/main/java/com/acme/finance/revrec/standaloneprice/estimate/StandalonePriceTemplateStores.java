package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceTemplateStores {
    private StandalonePriceTemplateStores() {}

    public static StandalonePriceTemplateStore newMemoryStandalonePriceTemplateStore() {
        return new MemoryStandalonePriceTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceTemplateStore newCachedStandalonePriceTemplateStore(StandalonePriceTemplateStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceTemplateStore(
                inner,
                Caches.<StandalonePriceTemplate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceTemplate> findStandalonePriceTemplates(StandalonePriceTemplateStore store, StandalonePriceTemplateQuery query) {
        return query.apply(store.list());
    }
}
