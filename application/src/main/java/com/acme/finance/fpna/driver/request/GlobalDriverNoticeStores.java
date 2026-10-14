package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDriverNoticeStores {
    private GlobalDriverNoticeStores() {}

    public static GlobalDriverNoticeStore newMemoryGlobalDriverNoticeStore() {
        return new MemoryGlobalDriverNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDriverNoticeStore newCachedGlobalDriverNoticeStore(GlobalDriverNoticeStore inner, int ttl, Clock clock) {
        return new CachedGlobalDriverNoticeStore(inner, Caches.<GlobalDriverNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<GlobalDriverNotice> findGlobalDriverNotices(GlobalDriverNoticeStore store, GlobalDriverNoticeQuery query) {
        return query.apply(store.list());
    }
}
