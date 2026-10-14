package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingNoticeStores {
    private FilingNoticeStores() {}

    public static FilingNoticeStore newMemoryFilingNoticeStore() {
        return new MemoryFilingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingNoticeStore newCachedFilingNoticeStore(FilingNoticeStore inner, int ttl, Clock clock) {
        return new CachedFilingNoticeStore(inner, Caches.<FilingNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingNotice> findFilingNotices(FilingNoticeStore store, FilingNoticeQuery query) {
        return query.apply(store.list());
    }
}
