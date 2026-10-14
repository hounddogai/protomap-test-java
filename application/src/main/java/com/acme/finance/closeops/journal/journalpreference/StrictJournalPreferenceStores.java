package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictJournalPreferenceStores {
    private StrictJournalPreferenceStores() {}

    public static StrictJournalPreferenceStore newMemoryStrictJournalPreferenceStore() {
        return new MemoryStrictJournalPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictJournalPreferenceStore newCachedStrictJournalPreferenceStore(StrictJournalPreferenceStore inner, int ttl, Clock clock) {
        return new CachedStrictJournalPreferenceStore(
                inner,
                Caches.<StrictJournalPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictJournalPreference> findStrictJournalPreferences(StrictJournalPreferenceStore store, StrictJournalPreferenceQuery query) {
        return query.apply(store.list());
    }
}
