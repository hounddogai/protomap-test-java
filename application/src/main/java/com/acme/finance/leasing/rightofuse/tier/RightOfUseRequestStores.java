package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseRequestStores {
    private RightOfUseRequestStores() {}

    public static RightOfUseRequestStore newMemoryRightOfUseRequestStore() {
        return new MemoryRightOfUseRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseRequestStore newCachedRightOfUseRequestStore(RightOfUseRequestStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseRequestStore(inner, Caches.<RightOfUseRequest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RightOfUseRequest> findRightOfUseRequests(RightOfUseRequestStore store, RightOfUseRequestQuery query) {
        return query.apply(store.list());
    }
}
