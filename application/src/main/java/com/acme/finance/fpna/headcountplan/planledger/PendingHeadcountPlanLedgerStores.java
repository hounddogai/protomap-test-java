package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingHeadcountPlanLedgerStores {
    private PendingHeadcountPlanLedgerStores() {}

    public static PendingHeadcountPlanLedgerStore newMemoryPendingHeadcountPlanLedgerStore() {
        return new MemoryPendingHeadcountPlanLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingHeadcountPlanLedgerStore newCachedPendingHeadcountPlanLedgerStore(PendingHeadcountPlanLedgerStore inner, int ttl, Clock clock) {
        return new CachedPendingHeadcountPlanLedgerStore(
                inner,
                Caches.<PendingHeadcountPlanLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingHeadcountPlanLedger> findPendingHeadcountPlanLedgers(PendingHeadcountPlanLedgerStore store, PendingHeadcountPlanLedgerQuery query) {
        return query.apply(store.list());
    }
}
