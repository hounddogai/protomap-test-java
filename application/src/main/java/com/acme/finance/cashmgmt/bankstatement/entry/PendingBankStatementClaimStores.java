package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingBankStatementClaimStores {
    private PendingBankStatementClaimStores() {}

    public static PendingBankStatementClaimStore newMemoryPendingBankStatementClaimStore() {
        return new MemoryPendingBankStatementClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingBankStatementClaimStore newCachedPendingBankStatementClaimStore(PendingBankStatementClaimStore inner, int ttl, Clock clock) {
        return new CachedPendingBankStatementClaimStore(
                inner,
                Caches.<PendingBankStatementClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingBankStatementClaim> findPendingBankStatementClaims(PendingBankStatementClaimStore store, PendingBankStatementClaimQuery query) {
        return query.apply(store.list());
    }
}
