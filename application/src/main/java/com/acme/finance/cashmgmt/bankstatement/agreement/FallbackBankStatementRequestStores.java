package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackBankStatementRequestStores {
    private FallbackBankStatementRequestStores() {}

    public static FallbackBankStatementRequestStore newMemoryFallbackBankStatementRequestStore() {
        return new MemoryFallbackBankStatementRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackBankStatementRequestStore newCachedFallbackBankStatementRequestStore(FallbackBankStatementRequestStore inner, int ttl, Clock clock) {
        return new CachedFallbackBankStatementRequestStore(
                inner,
                Caches.<FallbackBankStatementRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackBankStatementRequest> findFallbackBankStatementRequests(FallbackBankStatementRequestStore store, FallbackBankStatementRequestQuery query) {
        return query.apply(store.list());
    }
}
