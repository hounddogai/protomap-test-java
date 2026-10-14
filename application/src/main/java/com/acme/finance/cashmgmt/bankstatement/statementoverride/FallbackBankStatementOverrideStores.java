package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackBankStatementOverrideStores {
    private FallbackBankStatementOverrideStores() {}

    public static FallbackBankStatementOverrideStore newMemoryFallbackBankStatementOverrideStore() {
        return new MemoryFallbackBankStatementOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackBankStatementOverrideStore newCachedFallbackBankStatementOverrideStore(FallbackBankStatementOverrideStore inner, int ttl, Clock clock) {
        return new CachedFallbackBankStatementOverrideStore(
                inner,
                Caches.<FallbackBankStatementOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackBankStatementOverride> findFallbackBankStatementOverrides(FallbackBankStatementOverrideStore store, FallbackBankStatementOverrideQuery query) {
        return query.apply(store.list());
    }
}
