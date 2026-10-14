package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralNoticeStores {
    private DeferralNoticeStores() {}

    public static DeferralNoticeStore newMemoryDeferralNoticeStore() {
        return new MemoryDeferralNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralNoticeStore newCachedDeferralNoticeStore(DeferralNoticeStore inner, int ttl, Clock clock) {
        return new CachedDeferralNoticeStore(inner, Caches.<DeferralNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralNotice> findDeferralNotices(DeferralNoticeStore store, DeferralNoticeQuery query) {
        return query.apply(store.list());
    }
}
