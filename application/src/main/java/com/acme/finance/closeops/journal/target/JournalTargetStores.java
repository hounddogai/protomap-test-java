package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalTargetStores {
    private JournalTargetStores() {}

    public static JournalTargetStore newMemoryJournalTargetStore() {
        return new MemoryJournalTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalTargetStore newCachedJournalTargetStore(JournalTargetStore inner, int ttl, Clock clock) {
        return new CachedJournalTargetStore(inner, Caches.<JournalTarget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalTarget> findJournalTargets(JournalTargetStore store, JournalTargetQuery query) {
        return query.apply(store.list());
    }
}
