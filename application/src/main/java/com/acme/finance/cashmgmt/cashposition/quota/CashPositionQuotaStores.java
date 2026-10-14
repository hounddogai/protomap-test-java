package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionQuotaStores {
    private CashPositionQuotaStores() {}

    public static CashPositionQuotaStore newMemoryCashPositionQuotaStore() {
        return new MemoryCashPositionQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionQuotaStore newCachedCashPositionQuotaStore(CashPositionQuotaStore inner, int ttl, Clock clock) {
        return new CachedCashPositionQuotaStore(inner, Caches.<CashPositionQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CashPositionQuota> findCashPositionQuotas(CashPositionQuotaStore store, CashPositionQuotaQuery query) {
        return query.apply(store.list());
    }
}
