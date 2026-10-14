package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnClaimStores {
    private StatutoryReturnClaimStores() {}

    public static StatutoryReturnClaimStore newMemoryStatutoryReturnClaimStore() {
        return new MemoryStatutoryReturnClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnClaimStore newCachedStatutoryReturnClaimStore(StatutoryReturnClaimStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnClaimStore(
                inner,
                Caches.<StatutoryReturnClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnClaim> findStatutoryReturnClaims(StatutoryReturnClaimStore store, StatutoryReturnClaimQuery query) {
        return query.apply(store.list());
    }
}
