package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationNoticeStores {
    private EliminationNoticeStores() {}

    public static EliminationNoticeStore newMemoryEliminationNoticeStore() {
        return new MemoryEliminationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationNoticeStore newCachedEliminationNoticeStore(EliminationNoticeStore inner, int ttl, Clock clock) {
        return new CachedEliminationNoticeStore(inner, Caches.<EliminationNotice>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<EliminationNotice> findEliminationNotices(EliminationNoticeStore store, EliminationNoticeQuery query) {
        return query.apply(store.list());
    }
}
