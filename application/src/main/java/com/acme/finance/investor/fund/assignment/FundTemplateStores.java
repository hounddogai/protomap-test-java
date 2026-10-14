package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundTemplateStores {
    private FundTemplateStores() {}

    public static FundTemplateStore newMemoryFundTemplateStore() {
        return new MemoryFundTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundTemplateStore newCachedFundTemplateStore(FundTemplateStore inner, int ttl, Clock clock) {
        return new CachedFundTemplateStore(inner, Caches.<FundTemplate>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FundTemplate> findFundTemplates(FundTemplateStore store, FundTemplateQuery query) {
        return query.apply(store.list());
    }
}
