package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientProvisionBundleStores {
    private LenientProvisionBundleStores() {}

    public static LenientProvisionBundleStore newMemoryLenientProvisionBundleStore() {
        return new MemoryLenientProvisionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientProvisionBundleStore newCachedLenientProvisionBundleStore(LenientProvisionBundleStore inner, int ttl, Clock clock) {
        return new CachedLenientProvisionBundleStore(
                inner,
                Caches.<LenientProvisionBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientProvisionBundle> findLenientProvisionBundles(LenientProvisionBundleStore store, LenientProvisionBundleQuery query) {
        return query.apply(store.list());
    }
}
