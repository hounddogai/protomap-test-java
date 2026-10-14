package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAccrualNoticeStores {
    private LegacyAccrualNoticeStores() {}

    public static LegacyAccrualNoticeStore newMemoryLegacyAccrualNoticeStore() {
        return new MemoryLegacyAccrualNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAccrualNoticeStore newCachedLegacyAccrualNoticeStore(LegacyAccrualNoticeStore inner, int ttl, Clock clock) {
        return new CachedLegacyAccrualNoticeStore(inner, Caches.<LegacyAccrualNotice>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LegacyAccrualNotice> findLegacyAccrualNotices(LegacyAccrualNoticeStore store, LegacyAccrualNoticeQuery query) {
        return query.apply(store.list());
    }
}
