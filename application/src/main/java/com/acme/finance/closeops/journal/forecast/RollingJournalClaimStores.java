package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingJournalClaimStores {
    private RollingJournalClaimStores() {}

    public static RollingJournalClaimStore newMemoryRollingJournalClaimStore() {
        return new MemoryRollingJournalClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingJournalClaimStore newCachedRollingJournalClaimStore(RollingJournalClaimStore inner, int ttl, Clock clock) {
        return new CachedRollingJournalClaimStore(
                inner,
                Caches.<RollingJournalClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingJournalClaim> findRollingJournalClaims(RollingJournalClaimStore store, RollingJournalClaimQuery query) {
        return query.apply(store.list());
    }
}
