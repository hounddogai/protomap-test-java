package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalBatchStores {
    private JournalBatchStores() {}

    public static JournalBatchStore newMemoryJournalBatchStore() {
        return new MemoryJournalBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalBatchStore newCachedJournalBatchStore(JournalBatchStore inner, int ttl, Clock clock) {
        return new CachedJournalBatchStore(inner, Caches.<JournalBatch>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalBatch> findJournalBatches(JournalBatchStore store, JournalBatchQuery query) {
        return query.apply(store.list());
    }
}
