package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAllocationProfileStores {
    private CappedAllocationProfileStores() {}

    public static CappedAllocationProfileStore newMemoryCappedAllocationProfileStore() {
        return new MemoryCappedAllocationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAllocationProfileStore newCachedCappedAllocationProfileStore(CappedAllocationProfileStore inner, int ttl, Clock clock) {
        return new CachedCappedAllocationProfileStore(
                inner,
                Caches.<CappedAllocationProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedAllocationProfile> findCappedAllocationProfiles(CappedAllocationProfileStore store, CappedAllocationProfileQuery query) {
        return query.apply(store.list());
    }
}
