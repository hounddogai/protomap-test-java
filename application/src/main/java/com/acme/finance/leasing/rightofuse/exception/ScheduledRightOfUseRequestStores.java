package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRightOfUseRequestStores {
    private ScheduledRightOfUseRequestStores() {}

    public static ScheduledRightOfUseRequestStore newMemoryScheduledRightOfUseRequestStore() {
        return new MemoryScheduledRightOfUseRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRightOfUseRequestStore newCachedScheduledRightOfUseRequestStore(ScheduledRightOfUseRequestStore inner, int ttl, Clock clock) {
        return new CachedScheduledRightOfUseRequestStore(
                inner,
                Caches.<ScheduledRightOfUseRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRightOfUseRequest> findScheduledRightOfUseRequests(ScheduledRightOfUseRequestStore store, ScheduledRightOfUseRequestQuery query) {
        return query.apply(store.list());
    }
}
