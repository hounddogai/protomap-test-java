package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalProvisionExceptionStores {
    private RegionalProvisionExceptionStores() {}

    public static RegionalProvisionExceptionStore newMemoryRegionalProvisionExceptionStore() {
        return new MemoryRegionalProvisionExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalProvisionExceptionStore newCachedRegionalProvisionExceptionStore(RegionalProvisionExceptionStore inner, int ttl, Clock clock) {
        return new CachedRegionalProvisionExceptionStore(
                inner,
                Caches.<RegionalProvisionException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalProvisionException> findRegionalProvisionExceptions(RegionalProvisionExceptionStore store, RegionalProvisionExceptionQuery query) {
        return query.apply(store.list());
    }
}
