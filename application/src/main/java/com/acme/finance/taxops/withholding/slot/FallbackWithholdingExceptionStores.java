package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackWithholdingExceptionStores {
    private FallbackWithholdingExceptionStores() {}

    public static FallbackWithholdingExceptionStore newMemoryFallbackWithholdingExceptionStore() {
        return new MemoryFallbackWithholdingExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackWithholdingExceptionStore newCachedFallbackWithholdingExceptionStore(FallbackWithholdingExceptionStore inner, int ttl, Clock clock) {
        return new CachedFallbackWithholdingExceptionStore(
                inner,
                Caches.<FallbackWithholdingException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackWithholdingException> findFallbackWithholdingExceptions(FallbackWithholdingExceptionStore store, FallbackWithholdingExceptionQuery query) {
        return query.apply(store.list());
    }
}
