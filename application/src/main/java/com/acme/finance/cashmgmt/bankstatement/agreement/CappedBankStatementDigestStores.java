package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedBankStatementDigestStores {
    private CappedBankStatementDigestStores() {}

    public static CappedBankStatementDigestStore newMemoryCappedBankStatementDigestStore() {
        return new MemoryCappedBankStatementDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedBankStatementDigestStore newCachedCappedBankStatementDigestStore(CappedBankStatementDigestStore inner, int ttl, Clock clock) {
        return new CachedCappedBankStatementDigestStore(
                inner,
                Caches.<CappedBankStatementDigest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedBankStatementDigest> findCappedBankStatementDigests(CappedBankStatementDigestStore store, CappedBankStatementDigestQuery query) {
        return query.apply(store.list());
    }
}
