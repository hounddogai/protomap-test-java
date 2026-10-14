package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalManifestStores {
    private JournalManifestStores() {}

    public static JournalManifestStore newMemoryJournalManifestStore() {
        return new MemoryJournalManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalManifestStore newCachedJournalManifestStore(JournalManifestStore inner, int ttl, Clock clock) {
        return new CachedJournalManifestStore(inner, Caches.<JournalManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<JournalManifest> findJournalManifests(JournalManifestStore store, JournalManifestQuery query) {
        return query.apply(store.list());
    }
}
