package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictFilingNoticeStores {
    private StrictFilingNoticeStores() {}

    public static StrictFilingNoticeStore newMemoryStrictFilingNoticeStore() {
        return new MemoryStrictFilingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictFilingNoticeStore newCachedStrictFilingNoticeStore(StrictFilingNoticeStore inner, int ttl, Clock clock) {
        return new CachedStrictFilingNoticeStore(inner, Caches.<StrictFilingNotice>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<StrictFilingNotice> findStrictFilingNotices(StrictFilingNoticeStore store, StrictFilingNoticeQuery query) {
        return query.apply(store.list());
    }
}
