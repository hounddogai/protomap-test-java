package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCapitalCallNoticeStores {
    private DefaultCapitalCallNoticeStores() {}

    public static DefaultCapitalCallNoticeStore newMemoryDefaultCapitalCallNoticeStore() {
        return new MemoryDefaultCapitalCallNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCapitalCallNoticeStore newCachedDefaultCapitalCallNoticeStore(DefaultCapitalCallNoticeStore inner, int ttl, Clock clock) {
        return new CachedDefaultCapitalCallNoticeStore(
                inner,
                Caches.<DefaultCapitalCallNotice>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCapitalCallNotice> findDefaultCapitalCallNotices(DefaultCapitalCallNoticeStore store, DefaultCapitalCallNoticeQuery query) {
        return query.apply(store.list());
    }
}
