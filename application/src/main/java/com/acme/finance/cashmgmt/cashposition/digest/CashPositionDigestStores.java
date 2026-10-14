package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionDigestStores {
    private CashPositionDigestStores() {}

    public static CashPositionDigestStore newMemoryCashPositionDigestStore() {
        return new MemoryCashPositionDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionDigestStore newCachedCashPositionDigestStore(CashPositionDigestStore inner, int ttl, Clock clock) {
        return new CachedCashPositionDigestStore(inner, Caches.<CashPositionDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CashPositionDigest> findCashPositionDigests(CashPositionDigestStore store, CashPositionDigestQuery query) {
        return query.apply(store.list());
    }
}
