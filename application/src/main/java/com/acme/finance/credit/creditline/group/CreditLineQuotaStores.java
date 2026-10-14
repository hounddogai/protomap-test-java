package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineQuotaStores {
    private CreditLineQuotaStores() {}

    public static CreditLineQuotaStore newMemoryCreditLineQuotaStore() {
        return new MemoryCreditLineQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineQuotaStore newCachedCreditLineQuotaStore(CreditLineQuotaStore inner, int ttl, Clock clock) {
        return new CachedCreditLineQuotaStore(inner, Caches.<CreditLineQuota>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineQuota> findCreditLineQuotas(CreditLineQuotaStore store, CreditLineQuotaQuery query) {
        return query.apply(store.list());
    }
}
