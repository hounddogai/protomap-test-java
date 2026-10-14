package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanLedgerStores {
    private HeadcountPlanLedgerStores() {}

    public static HeadcountPlanLedgerStore newMemoryHeadcountPlanLedgerStore() {
        return new MemoryHeadcountPlanLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanLedgerStore newCachedHeadcountPlanLedgerStore(HeadcountPlanLedgerStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanLedgerStore(
                inner,
                Caches.<HeadcountPlanLedger>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanLedger> findHeadcountPlanLedgers(HeadcountPlanLedgerStore store, HeadcountPlanLedgerQuery query) {
        return query.apply(store.list());
    }
}
