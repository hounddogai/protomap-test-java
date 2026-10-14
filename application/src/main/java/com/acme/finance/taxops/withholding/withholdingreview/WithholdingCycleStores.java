package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingCycleStores {
    private WithholdingCycleStores() {}

    public static WithholdingCycleStore newMemoryWithholdingCycleStore() {
        return new MemoryWithholdingCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingCycleStore newCachedWithholdingCycleStore(WithholdingCycleStore inner, int ttl, Clock clock) {
        return new CachedWithholdingCycleStore(inner, Caches.<WithholdingCycle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<WithholdingCycle> findWithholdingCycles(WithholdingCycleStore store, WithholdingCycleQuery query) {
        return query.apply(store.list());
    }
}
