package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictJournalClaimStores {
    private StrictJournalClaimStores() {}

    public static StrictJournalClaimStore newMemoryStrictJournalClaimStore() {
        return new MemoryStrictJournalClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictJournalClaimStore newCachedStrictJournalClaimStore(StrictJournalClaimStore inner, int ttl, Clock clock) {
        return new CachedStrictJournalClaimStore(inner, Caches.<StrictJournalClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<StrictJournalClaim> findStrictJournalClaims(StrictJournalClaimStore store, StrictJournalClaimQuery query) {
        return query.apply(store.list());
    }
}
