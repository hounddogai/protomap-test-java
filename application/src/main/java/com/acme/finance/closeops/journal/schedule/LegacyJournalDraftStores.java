package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyJournalDraftStores {
    private LegacyJournalDraftStores() {}

    public static LegacyJournalDraftStore newMemoryLegacyJournalDraftStore() {
        return new MemoryLegacyJournalDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyJournalDraftStore newCachedLegacyJournalDraftStore(LegacyJournalDraftStore inner, int ttl, Clock clock) {
        return new CachedLegacyJournalDraftStore(inner, Caches.<LegacyJournalDraft>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LegacyJournalDraft> findLegacyJournalDrafts(LegacyJournalDraftStore store, LegacyJournalDraftQuery query) {
        return query.apply(store.list());
    }
}
