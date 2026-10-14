package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledEliminationNoticeStores {
    private ScheduledEliminationNoticeStores() {}

    public static ScheduledEliminationNoticeStore newMemoryScheduledEliminationNoticeStore() {
        return new MemoryScheduledEliminationNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledEliminationNoticeStore newCachedScheduledEliminationNoticeStore(ScheduledEliminationNoticeStore inner, int ttl, Clock clock) {
        return new CachedScheduledEliminationNoticeStore(
                inner,
                Caches.<ScheduledEliminationNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledEliminationNotice> findScheduledEliminationNotices(ScheduledEliminationNoticeStore store, ScheduledEliminationNoticeQuery query) {
        return query.apply(store.list());
    }
}
