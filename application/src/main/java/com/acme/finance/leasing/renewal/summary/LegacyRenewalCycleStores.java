package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyRenewalCycleStores {
    private LegacyRenewalCycleStores() {}

    public static LegacyRenewalCycleStore newMemoryLegacyRenewalCycleStore() {
        return new MemoryLegacyRenewalCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyRenewalCycleStore newCachedLegacyRenewalCycleStore(LegacyRenewalCycleStore inner, int ttl, Clock clock) {
        return new CachedLegacyRenewalCycleStore(inner, Caches.<LegacyRenewalCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LegacyRenewalCycle> findLegacyRenewalCycles(LegacyRenewalCycleStore store, LegacyRenewalCycleQuery query) {
        return query.apply(store.list());
    }
}
