package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalRightOfUseRequestStores {
    private GlobalRightOfUseRequestStores() {}

    public static GlobalRightOfUseRequestStore newMemoryGlobalRightOfUseRequestStore() {
        return new MemoryGlobalRightOfUseRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalRightOfUseRequestStore newCachedGlobalRightOfUseRequestStore(GlobalRightOfUseRequestStore inner, int ttl, Clock clock) {
        return new CachedGlobalRightOfUseRequestStore(
                inner,
                Caches.<GlobalRightOfUseRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalRightOfUseRequest> findGlobalRightOfUseRequests(GlobalRightOfUseRequestStore store, GlobalRightOfUseRequestQuery query) {
        return query.apply(store.list());
    }
}
