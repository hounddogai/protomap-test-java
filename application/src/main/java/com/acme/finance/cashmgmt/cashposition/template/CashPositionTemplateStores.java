package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionTemplateStores {
    private CashPositionTemplateStores() {}

    public static CashPositionTemplateStore newMemoryCashPositionTemplateStore() {
        return new MemoryCashPositionTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionTemplateStore newCachedCashPositionTemplateStore(CashPositionTemplateStore inner, int ttl, Clock clock) {
        return new CachedCashPositionTemplateStore(
                inner,
                Caches.<CashPositionTemplate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionTemplate> findCashPositionTemplates(CashPositionTemplateStore store, CashPositionTemplateQuery query) {
        return query.apply(store.list());
    }
}
