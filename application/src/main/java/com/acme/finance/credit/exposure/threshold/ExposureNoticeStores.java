package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureNoticeStores {
    private ExposureNoticeStores() {}

    public static ExposureNoticeStore newMemoryExposureNoticeStore() {
        return new MemoryExposureNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureNoticeStore newCachedExposureNoticeStore(ExposureNoticeStore inner, int ttl, Clock clock) {
        return new CachedExposureNoticeStore(inner, Caches.<ExposureNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureNotice> findExposureNotices(ExposureNoticeStore store, ExposureNoticeQuery query) {
        return query.apply(store.list());
    }
}
