package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalProvisionBaselineStores {
    private GlobalProvisionBaselineStores() {}

    public static GlobalProvisionBaselineStore newMemoryGlobalProvisionBaselineStore() {
        return new MemoryGlobalProvisionBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalProvisionBaselineStore newCachedGlobalProvisionBaselineStore(GlobalProvisionBaselineStore inner, int ttl, Clock clock) {
        return new CachedGlobalProvisionBaselineStore(
                inner,
                Caches.<GlobalProvisionBaseline>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalProvisionBaseline> findGlobalProvisionBaselines(GlobalProvisionBaselineStore store, GlobalProvisionBaselineQuery query) {
        return query.apply(store.list());
    }
}
