package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementClaimStores {
    private BankStatementClaimStores() {}

    public static BankStatementClaimStore newMemoryBankStatementClaimStore() {
        return new MemoryBankStatementClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementClaimStore newCachedBankStatementClaimStore(BankStatementClaimStore inner, int ttl, Clock clock) {
        return new CachedBankStatementClaimStore(inner, Caches.<BankStatementClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<BankStatementClaim> findBankStatementClaims(BankStatementClaimStore store, BankStatementClaimQuery query) {
        return query.apply(store.list());
    }
}
