package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCreditLineGroupStores {
    private ManualCreditLineGroupStores() {}

    public static ManualCreditLineGroupStore newMemoryManualCreditLineGroupStore() {
        return new MemoryManualCreditLineGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCreditLineGroupStore newCachedManualCreditLineGroupStore(ManualCreditLineGroupStore inner, int ttl, Clock clock) {
        return new CachedManualCreditLineGroupStore(
                inner,
                Caches.<ManualCreditLineGroup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualCreditLineGroup> findManualCreditLineGroups(ManualCreditLineGroupStore store, ManualCreditLineGroupQuery query) {
        return query.apply(store.list());
    }
}
