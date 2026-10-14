package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementMetricStores {
    private BankStatementMetricStores() {}

    public static BankStatementMetricStore newMemoryBankStatementMetricStore() {
        return new MemoryBankStatementMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementMetricStore newCachedBankStatementMetricStore(BankStatementMetricStore inner, int ttl, Clock clock) {
        return new CachedBankStatementMetricStore(
                inner,
                Caches.<BankStatementMetric>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementMetric> findBankStatementMetrics(BankStatementMetricStore store, BankStatementMetricQuery query) {
        return query.apply(store.list());
    }
}
