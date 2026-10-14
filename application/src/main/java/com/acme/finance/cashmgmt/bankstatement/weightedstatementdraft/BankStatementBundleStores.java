package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementBundleStores {
    private BankStatementBundleStores() {}

    public static BankStatementBundleStore newMemoryBankStatementBundleStore() {
        return new MemoryBankStatementBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementBundleStore newCachedBankStatementBundleStore(BankStatementBundleStore inner, int ttl, Clock clock) {
        return new CachedBankStatementBundleStore(
                inner,
                Caches.<BankStatementBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementBundle> findBankStatementBundles(BankStatementBundleStore store, BankStatementBundleQuery query) {
        return query.apply(store.list());
    }
}
