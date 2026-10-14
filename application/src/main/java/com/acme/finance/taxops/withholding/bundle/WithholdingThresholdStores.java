package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingThresholdStores {
    private WithholdingThresholdStores() {}

    public static WithholdingThresholdStore newMemoryWithholdingThresholdStore() {
        return new MemoryWithholdingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingThresholdStore newCachedWithholdingThresholdStore(WithholdingThresholdStore inner, int ttl, Clock clock) {
        return new CachedWithholdingThresholdStore(
                inner,
                Caches.<WithholdingThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingThreshold> findWithholdingThresholds(WithholdingThresholdStore store, WithholdingThresholdQuery query) {
        return query.apply(store.list());
    }
}
