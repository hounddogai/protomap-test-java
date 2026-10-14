package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackContractExceptionStores {
    private FallbackContractExceptionStores() {}

    public static FallbackContractExceptionStore newMemoryFallbackContractExceptionStore() {
        return new MemoryFallbackContractExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackContractExceptionStore newCachedFallbackContractExceptionStore(FallbackContractExceptionStore inner, int ttl, Clock clock) {
        return new CachedFallbackContractExceptionStore(
                inner,
                Caches.<FallbackContractException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackContractException> findFallbackContractExceptions(FallbackContractExceptionStore store, FallbackContractExceptionQuery query) {
        return query.apply(store.list());
    }
}
