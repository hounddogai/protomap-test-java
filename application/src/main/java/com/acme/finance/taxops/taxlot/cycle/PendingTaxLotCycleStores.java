package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTaxLotCycleStores {
    private PendingTaxLotCycleStores() {}

    public static PendingTaxLotCycleStore newMemoryPendingTaxLotCycleStore() {
        return new MemoryPendingTaxLotCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTaxLotCycleStore newCachedPendingTaxLotCycleStore(PendingTaxLotCycleStore inner, int ttl, Clock clock) {
        return new CachedPendingTaxLotCycleStore(inner, Caches.<PendingTaxLotCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PendingTaxLotCycle> findPendingTaxLotCycles(PendingTaxLotCycleStore store, PendingTaxLotCycleQuery query) {
        return query.apply(store.list());
    }
}
