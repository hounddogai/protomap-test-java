package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingEstimateStores {
    private WithholdingEstimateStores() {}

    public static WithholdingEstimateStore newMemoryWithholdingEstimateStore() {
        return new MemoryWithholdingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingEstimateStore newCachedWithholdingEstimateStore(WithholdingEstimateStore inner, int ttl, Clock clock) {
        return new CachedWithholdingEstimateStore(
                inner,
                Caches.<WithholdingEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingEstimate> findWithholdingEstimates(WithholdingEstimateStore store, WithholdingEstimateQuery query) {
        return query.apply(store.list());
    }
}
