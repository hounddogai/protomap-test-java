package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientProvisionWindowStores {
    private LenientProvisionWindowStores() {}

    public static LenientProvisionWindowStore newMemoryLenientProvisionWindowStore() {
        return new MemoryLenientProvisionWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientProvisionWindowStore newCachedLenientProvisionWindowStore(LenientProvisionWindowStore inner, int ttl, Clock clock) {
        return new CachedLenientProvisionWindowStore(
                inner,
                Caches.<LenientProvisionWindow>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientProvisionWindow> findLenientProvisionWindows(LenientProvisionWindowStore store, LenientProvisionWindowQuery query) {
        return query.apply(store.list());
    }
}
