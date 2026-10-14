package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineNoticeStores {
    private CreditLineNoticeStores() {}

    public static CreditLineNoticeStore newMemoryCreditLineNoticeStore() {
        return new MemoryCreditLineNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineNoticeStore newCachedCreditLineNoticeStore(CreditLineNoticeStore inner, int ttl, Clock clock) {
        return new CachedCreditLineNoticeStore(inner, Caches.<CreditLineNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineNotice> findCreditLineNotices(CreditLineNoticeStore store, CreditLineNoticeQuery query) {
        return query.apply(store.list());
    }
}
