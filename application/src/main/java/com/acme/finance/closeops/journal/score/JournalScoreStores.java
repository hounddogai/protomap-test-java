package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalScoreStores {
    private JournalScoreStores() {}

    public static JournalScoreStore newMemoryJournalScoreStore() {
        return new MemoryJournalScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalScoreStore newCachedJournalScoreStore(JournalScoreStore inner, int ttl, Clock clock) {
        return new CachedJournalScoreStore(inner, Caches.<JournalScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<JournalScore> findJournalScores(JournalScoreStore store, JournalScoreQuery query) {
        return query.apply(store.list());
    }
}
