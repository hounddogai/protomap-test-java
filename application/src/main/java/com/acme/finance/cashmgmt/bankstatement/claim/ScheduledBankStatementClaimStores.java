package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledBankStatementClaimStores {
    private ScheduledBankStatementClaimStores() {}

    public static ScheduledBankStatementClaimStore newMemoryScheduledBankStatementClaimStore() {
        return new MemoryScheduledBankStatementClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledBankStatementClaimStore newCachedScheduledBankStatementClaimStore(ScheduledBankStatementClaimStore inner, int ttl, Clock clock) {
        return new CachedScheduledBankStatementClaimStore(
                inner,
                Caches.<ScheduledBankStatementClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledBankStatementClaim> findScheduledBankStatementClaims(ScheduledBankStatementClaimStore store, ScheduledBankStatementClaimQuery query) {
        return query.apply(store.list());
    }
}
