package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientNavNoticeStores {
    private LenientNavNoticeStores() {}

    public static LenientNavNoticeStore newMemoryLenientNavNoticeStore() {
        return new MemoryLenientNavNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientNavNoticeStore newCachedLenientNavNoticeStore(LenientNavNoticeStore inner, int ttl, Clock clock) {
        return new CachedLenientNavNoticeStore(inner, Caches.<LenientNavNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LenientNavNotice> findLenientNavNotices(LenientNavNoticeStore store, LenientNavNoticeQuery query) {
        return query.apply(store.list());
    }
}
