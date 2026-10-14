package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedProvisionExceptionStores {
    private CappedProvisionExceptionStores() {}

    public static CappedProvisionExceptionStore newMemoryCappedProvisionExceptionStore() {
        return new MemoryCappedProvisionExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedProvisionExceptionStore newCachedCappedProvisionExceptionStore(CappedProvisionExceptionStore inner, int ttl, Clock clock) {
        return new CachedCappedProvisionExceptionStore(
                inner,
                Caches.<CappedProvisionException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedProvisionException> findCappedProvisionExceptions(CappedProvisionExceptionStore store, CappedProvisionExceptionQuery query) {
        return query.apply(store.list());
    }
}
