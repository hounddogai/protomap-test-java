package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachLedgerStores {
    private LimitBreachLedgerStores() {}

    public static LimitBreachLedgerStore newMemoryLimitBreachLedgerStore() {
        return new MemoryLimitBreachLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachLedgerStore newCachedLimitBreachLedgerStore(LimitBreachLedgerStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachLedgerStore(inner, Caches.<LimitBreachLedger>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LimitBreachLedger> findLimitBreachLedgers(LimitBreachLedgerStore store, LimitBreachLedgerQuery query) {
        return query.apply(store.list());
    }
}
