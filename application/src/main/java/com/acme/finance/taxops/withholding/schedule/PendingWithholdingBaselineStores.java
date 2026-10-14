package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingWithholdingBaselineStores {
    private PendingWithholdingBaselineStores() {}

    public static PendingWithholdingBaselineStore newMemoryPendingWithholdingBaselineStore() {
        return new MemoryPendingWithholdingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingWithholdingBaselineStore newCachedPendingWithholdingBaselineStore(PendingWithholdingBaselineStore inner, int ttl, Clock clock) {
        return new CachedPendingWithholdingBaselineStore(
                inner,
                Caches.<PendingWithholdingBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingWithholdingBaseline> findPendingWithholdingBaselines(PendingWithholdingBaselineStore store, PendingWithholdingBaselineQuery query) {
        return query.apply(store.list());
    }
}
