package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAllocationNoticeStores {
    private StrictAllocationNoticeStores() {}

    public static StrictAllocationNoticeStore newMemoryStrictAllocationNoticeStore() {
        return new MemoryStrictAllocationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAllocationNoticeStore newCachedStrictAllocationNoticeStore(StrictAllocationNoticeStore inner, int ttl, Clock clock) {
        return new CachedStrictAllocationNoticeStore(
                inner,
                Caches.<StrictAllocationNotice>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictAllocationNotice> findStrictAllocationNotices(StrictAllocationNoticeStore store, StrictAllocationNoticeQuery query) {
        return query.apply(store.list());
    }
}
