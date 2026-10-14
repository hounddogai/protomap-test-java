package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementVarianceStores {
    private BankStatementVarianceStores() {}

    public static BankStatementVarianceStore newMemoryBankStatementVarianceStore() {
        return new MemoryBankStatementVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementVarianceStore newCachedBankStatementVarianceStore(BankStatementVarianceStore inner, int ttl, Clock clock) {
        return new CachedBankStatementVarianceStore(
                inner,
                Caches.<BankStatementVariance>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementVariance> findBankStatementVariances(BankStatementVarianceStore store, BankStatementVarianceQuery query) {
        return query.apply(store.list());
    }
}
