package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingNoticeStores {
    private WithholdingNoticeStores() {}

    public static WithholdingNoticeStore newMemoryWithholdingNoticeStore() {
        return new MemoryWithholdingNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingNoticeStore newCachedWithholdingNoticeStore(WithholdingNoticeStore inner, int ttl, Clock clock) {
        return new CachedWithholdingNoticeStore(inner, Caches.<WithholdingNotice>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<WithholdingNotice> findWithholdingNotices(WithholdingNoticeStore store, WithholdingNoticeQuery query) {
        return query.apply(store.list());
    }
}
