package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingRollupStores {
    private WithholdingRollupStores() {}

    public static WithholdingRollupStore newMemoryWithholdingRollupStore() {
        return new MemoryWithholdingRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingRollupStore newCachedWithholdingRollupStore(WithholdingRollupStore inner, int ttl, Clock clock) {
        return new CachedWithholdingRollupStore(inner, Caches.<WithholdingRollup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<WithholdingRollup> findWithholdingRollups(WithholdingRollupStore store, WithholdingRollupQuery query) {
        return query.apply(store.list());
    }
}
