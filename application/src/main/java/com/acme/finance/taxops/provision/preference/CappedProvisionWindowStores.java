package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedProvisionWindowStores {
    private CappedProvisionWindowStores() {}

    public static CappedProvisionWindowStore newMemoryCappedProvisionWindowStore() {
        return new MemoryCappedProvisionWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedProvisionWindowStore newCachedCappedProvisionWindowStore(CappedProvisionWindowStore inner, int ttl, Clock clock) {
        return new CachedCappedProvisionWindowStore(
                inner,
                Caches.<CappedProvisionWindow>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedProvisionWindow> findCappedProvisionWindows(CappedProvisionWindowStore store, CappedProvisionWindowQuery query) {
        return query.apply(store.list());
    }
}
