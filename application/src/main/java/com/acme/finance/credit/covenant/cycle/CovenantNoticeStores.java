package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantNoticeStores {
    private CovenantNoticeStores() {}

    public static CovenantNoticeStore newMemoryCovenantNoticeStore() {
        return new MemoryCovenantNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantNoticeStore newCachedCovenantNoticeStore(CovenantNoticeStore inner, int ttl, Clock clock) {
        return new CachedCovenantNoticeStore(inner, Caches.<CovenantNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantNotice> findCovenantNotices(CovenantNoticeStore store, CovenantNoticeQuery query) {
        return query.apply(store.list());
    }
}
