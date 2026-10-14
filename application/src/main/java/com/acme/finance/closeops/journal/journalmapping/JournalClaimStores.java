package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalClaimStores {
    private JournalClaimStores() {}

    public static JournalClaimStore newMemoryJournalClaimStore() {
        return new MemoryJournalClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalClaimStore newCachedJournalClaimStore(JournalClaimStore inner, int ttl, Clock clock) {
        return new CachedJournalClaimStore(inner, Caches.<JournalClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalClaim> findJournalClaims(JournalClaimStore store, JournalClaimQuery query) {
        return query.apply(store.list());
    }
}
