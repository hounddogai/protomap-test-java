package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachNoticeStores {
    private LimitBreachNoticeStores() {}

    public static LimitBreachNoticeStore newMemoryLimitBreachNoticeStore() {
        return new MemoryLimitBreachNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachNoticeStore newCachedLimitBreachNoticeStore(LimitBreachNoticeStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachNoticeStore(inner, Caches.<LimitBreachNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachNotice> findLimitBreachNotices(LimitBreachNoticeStore store, LimitBreachNoticeQuery query) {
        return query.apply(store.list());
    }
}
