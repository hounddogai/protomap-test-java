package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineBundleStores {
    private CreditLineBundleStores() {}

    public static CreditLineBundleStore newMemoryCreditLineBundleStore() {
        return new MemoryCreditLineBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineBundleStore newCachedCreditLineBundleStore(CreditLineBundleStore inner, int ttl, Clock clock) {
        return new CachedCreditLineBundleStore(inner, Caches.<CreditLineBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CreditLineBundle> findCreditLineBundles(CreditLineBundleStore store, CreditLineBundleQuery query) {
        return query.apply(store.list());
    }
}
