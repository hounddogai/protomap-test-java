package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineRequestStores {
    private CreditLineRequestStores() {}

    public static CreditLineRequestStore newMemoryCreditLineRequestStore() {
        return new MemoryCreditLineRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineRequestStore newCachedCreditLineRequestStore(CreditLineRequestStore inner, int ttl, Clock clock) {
        return new CachedCreditLineRequestStore(inner, Caches.<CreditLineRequest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CreditLineRequest> findCreditLineRequests(CreditLineRequestStore store, CreditLineRequestQuery query) {
        return query.apply(store.list());
    }
}
