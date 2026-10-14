package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientJournalTierStores {
    private LenientJournalTierStores() {}

    public static LenientJournalTierStore newMemoryLenientJournalTierStore() {
        return new MemoryLenientJournalTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientJournalTierStore newCachedLenientJournalTierStore(LenientJournalTierStore inner, int ttl, Clock clock) {
        return new CachedLenientJournalTierStore(inner, Caches.<LenientJournalTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LenientJournalTier> findLenientJournalTiers(LenientJournalTierStore store, LenientJournalTierQuery query) {
        return query.apply(store.list());
    }
}
