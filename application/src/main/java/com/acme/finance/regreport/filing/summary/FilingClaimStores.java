package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingClaimStores {
    private FilingClaimStores() {}

    public static FilingClaimStore newMemoryFilingClaimStore() {
        return new MemoryFilingClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingClaimStore newCachedFilingClaimStore(FilingClaimStore inner, int ttl, Clock clock) {
        return new CachedFilingClaimStore(inner, Caches.<FilingClaim>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingClaim> findFilingClaims(FilingClaimStore store, FilingClaimQuery query) {
        return query.apply(store.list());
    }
}
