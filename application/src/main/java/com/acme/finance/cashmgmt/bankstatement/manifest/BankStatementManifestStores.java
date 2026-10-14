package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementManifestStores {
    private BankStatementManifestStores() {}

    public static BankStatementManifestStore newMemoryBankStatementManifestStore() {
        return new MemoryBankStatementManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementManifestStore newCachedBankStatementManifestStore(BankStatementManifestStore inner, int ttl, Clock clock) {
        return new CachedBankStatementManifestStore(
                inner,
                Caches.<BankStatementManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementManifest> findBankStatementManifests(BankStatementManifestStore store, BankStatementManifestQuery query) {
        return query.apply(store.list());
    }
}
