package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionLedgerStores {
    private DistributionLedgerStores() {}

    public static DistributionLedgerStore newMemoryDistributionLedgerStore() {
        return new MemoryDistributionLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionLedgerStore newCachedDistributionLedgerStore(DistributionLedgerStore inner, int ttl, Clock clock) {
        return new CachedDistributionLedgerStore(inner, Caches.<DistributionLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DistributionLedger> findDistributionLedgers(DistributionLedgerStore store, DistributionLedgerQuery query) {
        return query.apply(store.list());
    }
}
