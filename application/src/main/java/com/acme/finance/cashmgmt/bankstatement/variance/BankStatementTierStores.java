package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementTierStores {
    private BankStatementTierStores() {}

    public static BankStatementTierStore newMemoryBankStatementTierStore() {
        return new MemoryBankStatementTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementTierStore newCachedBankStatementTierStore(BankStatementTierStore inner, int ttl, Clock clock) {
        return new CachedBankStatementTierStore(inner, Caches.<BankStatementTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BankStatementTier> findBankStatementTiers(BankStatementTierStore store, BankStatementTierQuery query) {
        return query.apply(store.list());
    }
}
