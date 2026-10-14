package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachManifestStores {
    private PolicyBreachManifestStores() {}

    public static PolicyBreachManifestStore newMemoryPolicyBreachManifestStore() {
        return new MemoryPolicyBreachManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachManifestStore newCachedPolicyBreachManifestStore(PolicyBreachManifestStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachManifestStore(
                inner,
                Caches.<PolicyBreachManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachManifest> findPolicyBreachManifests(PolicyBreachManifestStore store, PolicyBreachManifestQuery query) {
        return query.apply(store.list());
    }
}
