package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalJournalDraftStores {
    private RegionalJournalDraftStores() {}

    public static RegionalJournalDraftStore newMemoryRegionalJournalDraftStore() {
        return new MemoryRegionalJournalDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalJournalDraftStore newCachedRegionalJournalDraftStore(RegionalJournalDraftStore inner, int ttl, Clock clock) {
        return new CachedRegionalJournalDraftStore(
                inner,
                Caches.<RegionalJournalDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalJournalDraft> findRegionalJournalDrafts(RegionalJournalDraftStore store, RegionalJournalDraftQuery query) {
        return query.apply(store.list());
    }
}
