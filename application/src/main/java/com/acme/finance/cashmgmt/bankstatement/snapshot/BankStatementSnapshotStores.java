package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementSnapshotStores {
    private BankStatementSnapshotStores() {}

    public static BankStatementSnapshotStore newMemoryBankStatementSnapshotStore() {
        return new MemoryBankStatementSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementSnapshotStore newCachedBankStatementSnapshotStore(BankStatementSnapshotStore inner, int ttl, Clock clock) {
        return new CachedBankStatementSnapshotStore(
                inner,
                Caches.<BankStatementSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementSnapshot> findBankStatementSnapshots(BankStatementSnapshotStore store, BankStatementSnapshotQuery query) {
        return query.apply(store.list());
    }
}
