package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceNoticeStores {
    private VarianceNoticeStores() {}

    public static VarianceNoticeStore newMemoryVarianceNoticeStore() {
        return new MemoryVarianceNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceNoticeStore newCachedVarianceNoticeStore(VarianceNoticeStore inner, int ttl, Clock clock) {
        return new CachedVarianceNoticeStore(inner, Caches.<VarianceNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VarianceNotice> findVarianceNotices(VarianceNoticeStore store, VarianceNoticeQuery query) {
        return query.apply(store.list());
    }
}
