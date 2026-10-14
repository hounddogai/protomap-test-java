package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundNoticeStores {
    private FundNoticeStores() {}

    public static FundNoticeStore newMemoryFundNoticeStore() {
        return new MemoryFundNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundNoticeStore newCachedFundNoticeStore(FundNoticeStore inner, int ttl, Clock clock) {
        return new CachedFundNoticeStore(inner, Caches.<FundNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FundNotice> findFundNotices(FundNoticeStore store, FundNoticeQuery query) {
        return query.apply(store.list());
    }
}
