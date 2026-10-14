package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveBankStatementQuotaStores {
    private AdaptiveBankStatementQuotaStores() {}

    public static AdaptiveBankStatementQuotaStore newMemoryAdaptiveBankStatementQuotaStore() {
        return new MemoryAdaptiveBankStatementQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveBankStatementQuotaStore newCachedAdaptiveBankStatementQuotaStore(AdaptiveBankStatementQuotaStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveBankStatementQuotaStore(
                inner,
                Caches.<AdaptiveBankStatementQuota>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveBankStatementQuota> findAdaptiveBankStatementQuotas(AdaptiveBankStatementQuotaStore store, AdaptiveBankStatementQuotaQuery query) {
        return query.apply(store.list());
    }
}
