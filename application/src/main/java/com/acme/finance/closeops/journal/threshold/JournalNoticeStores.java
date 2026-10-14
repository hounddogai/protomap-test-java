package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalNoticeStores {
    private JournalNoticeStores() {}

    public static JournalNoticeStore newMemoryJournalNoticeStore() {
        return new MemoryJournalNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalNoticeStore newCachedJournalNoticeStore(JournalNoticeStore inner, int ttl, Clock clock) {
        return new CachedJournalNoticeStore(inner, Caches.<JournalNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<JournalNotice> findJournalNotices(JournalNoticeStore store, JournalNoticeQuery query) {
        return query.apply(store.list());
    }
}
