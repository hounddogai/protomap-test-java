package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverClaimStores {
    private DriverClaimStores() {}

    public static DriverClaimStore newMemoryDriverClaimStore() {
        return new MemoryDriverClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverClaimStore newCachedDriverClaimStore(DriverClaimStore inner, int ttl, Clock clock) {
        return new CachedDriverClaimStore(inner, Caches.<DriverClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DriverClaim> findDriverClaims(DriverClaimStore store, DriverClaimQuery query) {
        return query.apply(store.list());
    }
}
