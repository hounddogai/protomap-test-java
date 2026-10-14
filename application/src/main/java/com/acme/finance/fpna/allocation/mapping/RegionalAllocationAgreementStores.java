package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAllocationAgreementStores {
    private RegionalAllocationAgreementStores() {}

    public static RegionalAllocationAgreementStore newMemoryRegionalAllocationAgreementStore() {
        return new MemoryRegionalAllocationAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAllocationAgreementStore newCachedRegionalAllocationAgreementStore(RegionalAllocationAgreementStore inner, int ttl, Clock clock) {
        return new CachedRegionalAllocationAgreementStore(
                inner,
                Caches.<RegionalAllocationAgreement>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAllocationAgreement> findRegionalAllocationAgreements(RegionalAllocationAgreementStore store, RegionalAllocationAgreementQuery query) {
        return query.apply(store.list());
    }
}
