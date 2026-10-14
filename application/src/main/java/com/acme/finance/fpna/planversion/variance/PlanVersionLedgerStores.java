package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionLedgerStores {
    private PlanVersionLedgerStores() {}

    public static PlanVersionLedgerStore newMemoryPlanVersionLedgerStore() {
        return new MemoryPlanVersionLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionLedgerStore newCachedPlanVersionLedgerStore(PlanVersionLedgerStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionLedgerStore(inner, Caches.<PlanVersionLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PlanVersionLedger> findPlanVersionLedgers(PlanVersionLedgerStore store, PlanVersionLedgerQuery query) {
        return query.apply(store.list());
    }
}
