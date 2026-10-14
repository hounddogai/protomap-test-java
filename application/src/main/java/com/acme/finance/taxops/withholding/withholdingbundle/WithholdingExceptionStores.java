package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingExceptionStores {
    private WithholdingExceptionStores() {}

    public static WithholdingExceptionStore newMemoryWithholdingExceptionStore() {
        return new MemoryWithholdingExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingExceptionStore newCachedWithholdingExceptionStore(WithholdingExceptionStore inner, int ttl, Clock clock) {
        return new CachedWithholdingExceptionStore(
                inner,
                Caches.<WithholdingException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingException> findWithholdingExceptions(WithholdingExceptionStore store, WithholdingExceptionQuery query) {
        return query.apply(store.list());
    }
}
