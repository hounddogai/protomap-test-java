package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalReconciliationExceptionStores {
    private RegionalReconciliationExceptionStores() {}

    public static RegionalReconciliationExceptionStore newMemoryRegionalReconciliationExceptionStore() {
        return new MemoryRegionalReconciliationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalReconciliationExceptionStore newCachedRegionalReconciliationExceptionStore(RegionalReconciliationExceptionStore inner, int ttl, Clock clock) {
        return new CachedRegionalReconciliationExceptionStore(
                inner,
                Caches.<RegionalReconciliationException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalReconciliationException> findRegionalReconciliationExceptions(RegionalReconciliationExceptionStore store, RegionalReconciliationExceptionQuery query) {
        return query.apply(store.list());
    }
}
