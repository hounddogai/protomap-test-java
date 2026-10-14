package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalQuotaStores {
    private JournalQuotaStores() {}

    public static JournalQuotaStore newMemoryJournalQuotaStore() {
        return new MemoryJournalQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalQuotaStore newCachedJournalQuotaStore(JournalQuotaStore inner, int ttl, Clock clock) {
        return new CachedJournalQuotaStore(inner, Caches.<JournalQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalQuota> findJournalQuotas(JournalQuotaStore store, JournalQuotaQuery query) {
        return query.apply(store.list());
    }
}
