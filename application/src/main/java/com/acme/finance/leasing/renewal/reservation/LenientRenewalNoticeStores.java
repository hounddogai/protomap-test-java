package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRenewalNoticeStores {
    private LenientRenewalNoticeStores() {}

    public static LenientRenewalNoticeStore newMemoryLenientRenewalNoticeStore() {
        return new MemoryLenientRenewalNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRenewalNoticeStore newCachedLenientRenewalNoticeStore(LenientRenewalNoticeStore inner, int ttl, Clock clock) {
        return new CachedLenientRenewalNoticeStore(
                inner,
                Caches.<LenientRenewalNotice>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientRenewalNotice> findLenientRenewalNotices(LenientRenewalNoticeStore store, LenientRenewalNoticeQuery query) {
        return query.apply(store.list());
    }
}
