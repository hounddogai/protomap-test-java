package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnNoticeStores {
    private StatutoryReturnNoticeStores() {}

    public static StatutoryReturnNoticeStore newMemoryStatutoryReturnNoticeStore() {
        return new MemoryStatutoryReturnNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnNoticeStore newCachedStatutoryReturnNoticeStore(StatutoryReturnNoticeStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnNoticeStore(
                inner,
                Caches.<StatutoryReturnNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnNotice> findStatutoryReturnNotices(StatutoryReturnNoticeStore store, StatutoryReturnNoticeQuery query) {
        return query.apply(store.list());
    }
}
