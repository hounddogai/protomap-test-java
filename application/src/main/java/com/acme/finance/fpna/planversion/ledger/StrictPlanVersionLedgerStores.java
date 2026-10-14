package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPlanVersionLedgerStores {
    private StrictPlanVersionLedgerStores() {}

    public static StrictPlanVersionLedgerStore newMemoryStrictPlanVersionLedgerStore() {
        return new MemoryStrictPlanVersionLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPlanVersionLedgerStore newCachedStrictPlanVersionLedgerStore(StrictPlanVersionLedgerStore inner, int ttl, Clock clock) {
        return new CachedStrictPlanVersionLedgerStore(
                inner,
                Caches.<StrictPlanVersionLedger>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictPlanVersionLedger> findStrictPlanVersionLedgers(StrictPlanVersionLedgerStore store, StrictPlanVersionLedgerQuery query) {
        return query.apply(store.list());
    }
}
