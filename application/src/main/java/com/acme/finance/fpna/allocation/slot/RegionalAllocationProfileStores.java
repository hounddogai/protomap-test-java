package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAllocationProfileStores {
    private RegionalAllocationProfileStores() {}

    public static RegionalAllocationProfileStore newMemoryRegionalAllocationProfileStore() {
        return new MemoryRegionalAllocationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAllocationProfileStore newCachedRegionalAllocationProfileStore(RegionalAllocationProfileStore inner, int ttl, Clock clock) {
        return new CachedRegionalAllocationProfileStore(
                inner,
                Caches.<RegionalAllocationProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAllocationProfile> findRegionalAllocationProfiles(RegionalAllocationProfileStore store, RegionalAllocationProfileQuery query) {
        return query.apply(store.list());
    }
}
