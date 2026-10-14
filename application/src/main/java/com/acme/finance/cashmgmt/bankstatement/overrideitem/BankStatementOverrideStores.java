package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementOverrideStores {
    private BankStatementOverrideStores() {}

    public static BankStatementOverrideStore newMemoryBankStatementOverrideStore() {
        return new MemoryBankStatementOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementOverrideStore newCachedBankStatementOverrideStore(BankStatementOverrideStore inner, int ttl, Clock clock) {
        return new CachedBankStatementOverrideStore(
                inner,
                Caches.<BankStatementOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementOverride> findBankStatementOverrides(BankStatementOverrideStore store, BankStatementOverrideQuery query) {
        return query.apply(store.list());
    }
}
