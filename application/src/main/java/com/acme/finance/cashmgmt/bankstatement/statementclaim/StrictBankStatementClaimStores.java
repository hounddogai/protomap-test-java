package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictBankStatementClaimStores {
    private StrictBankStatementClaimStores() {}

    public static StrictBankStatementClaimStore newMemoryStrictBankStatementClaimStore() {
        return new MemoryStrictBankStatementClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictBankStatementClaimStore newCachedStrictBankStatementClaimStore(StrictBankStatementClaimStore inner, int ttl, Clock clock) {
        return new CachedStrictBankStatementClaimStore(
                inner,
                Caches.<StrictBankStatementClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictBankStatementClaim> findStrictBankStatementClaims(StrictBankStatementClaimStore store, StrictBankStatementClaimQuery query) {
        return query.apply(store.list());
    }
}
