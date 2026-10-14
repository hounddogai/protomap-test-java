package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalDraftStores {
    private JournalDraftStores() {}

    public static JournalDraftStore newMemoryJournalDraftStore() {
        return new MemoryJournalDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalDraftStore newCachedJournalDraftStore(JournalDraftStore inner, int ttl, Clock clock) {
        return new CachedJournalDraftStore(inner, Caches.<JournalDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<JournalDraft> findJournalDrafts(JournalDraftStore store, JournalDraftQuery query) {
        return query.apply(store.list());
    }
}
