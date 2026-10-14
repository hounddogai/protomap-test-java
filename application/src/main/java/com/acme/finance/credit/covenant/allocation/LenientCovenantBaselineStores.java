package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCovenantBaselineStores {
    private LenientCovenantBaselineStores() {}

    public static LenientCovenantBaselineStore newMemoryLenientCovenantBaselineStore() {
        return new MemoryLenientCovenantBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCovenantBaselineStore newCachedLenientCovenantBaselineStore(LenientCovenantBaselineStore inner, int ttl, Clock clock) {
        return new CachedLenientCovenantBaselineStore(
                inner,
                Caches.<LenientCovenantBaseline>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientCovenantBaseline> findLenientCovenantBaselines(LenientCovenantBaselineStore store, LenientCovenantBaselineQuery query) {
        return query.apply(store.list());
    }
}
