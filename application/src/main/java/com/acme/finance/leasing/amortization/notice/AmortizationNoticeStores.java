package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationNoticeStores {
    private AmortizationNoticeStores() {}

    public static AmortizationNoticeStore newMemoryAmortizationNoticeStore() {
        return new MemoryAmortizationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationNoticeStore newCachedAmortizationNoticeStore(AmortizationNoticeStore inner, int ttl, Clock clock) {
        return new CachedAmortizationNoticeStore(inner, Caches.<AmortizationNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AmortizationNotice> findAmortizationNotices(AmortizationNoticeStore store, AmortizationNoticeQuery query) {
        return query.apply(store.list());
    }
}
