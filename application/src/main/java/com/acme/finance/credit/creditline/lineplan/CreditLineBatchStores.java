package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineBatchStores {
    private CreditLineBatchStores() {}

    public static CreditLineBatchStore newMemoryCreditLineBatchStore() {
        return new MemoryCreditLineBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineBatchStore newCachedCreditLineBatchStore(CreditLineBatchStore inner, int ttl, Clock clock) {
        return new CachedCreditLineBatchStore(inner, Caches.<CreditLineBatch>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CreditLineBatch> findCreditLineBatches(CreditLineBatchStore store, CreditLineBatchQuery query) {
        return query.apply(store.list());
    }
}
