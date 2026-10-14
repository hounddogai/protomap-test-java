package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionExceptionStores {
    private ProvisionExceptionStores() {}

    public static ProvisionExceptionStore newMemoryProvisionExceptionStore() {
        return new MemoryProvisionExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionExceptionStore newCachedProvisionExceptionStore(ProvisionExceptionStore inner, int ttl, Clock clock) {
        return new CachedProvisionExceptionStore(inner, Caches.<ProvisionException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionException> findProvisionExceptions(ProvisionExceptionStore store, ProvisionExceptionQuery query) {
        return query.apply(store.list());
    }
}
