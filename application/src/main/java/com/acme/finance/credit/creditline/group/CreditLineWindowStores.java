package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineWindowStores {
    private CreditLineWindowStores() {}

    public static CreditLineWindowStore newMemoryCreditLineWindowStore() {
        return new MemoryCreditLineWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineWindowStore newCachedCreditLineWindowStore(CreditLineWindowStore inner, int ttl, Clock clock) {
        return new CachedCreditLineWindowStore(inner, Caches.<CreditLineWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CreditLineWindow> findCreditLineWindows(CreditLineWindowStore store, CreditLineWindowQuery query) {
        return query.apply(store.list());
    }
}
