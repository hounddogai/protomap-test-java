package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineExceptionStores {
    private CreditLineExceptionStores() {}

    public static CreditLineExceptionStore newMemoryCreditLineExceptionStore() {
        return new MemoryCreditLineExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineExceptionStore newCachedCreditLineExceptionStore(CreditLineExceptionStore inner, int ttl, Clock clock) {
        return new CachedCreditLineExceptionStore(
                inner,
                Caches.<CreditLineException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CreditLineException> findCreditLineExceptions(CreditLineExceptionStore store, CreditLineExceptionQuery query) {
        return query.apply(store.list());
    }
}
