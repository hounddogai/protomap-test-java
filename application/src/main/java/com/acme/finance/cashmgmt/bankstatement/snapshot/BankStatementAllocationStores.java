package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementAllocationStores {
    private BankStatementAllocationStores() {}

    public static BankStatementAllocationStore newMemoryBankStatementAllocationStore() {
        return new MemoryBankStatementAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementAllocationStore newCachedBankStatementAllocationStore(BankStatementAllocationStore inner, int ttl, Clock clock) {
        return new CachedBankStatementAllocationStore(
                inner,
                Caches.<BankStatementAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementAllocation> findBankStatementAllocations(BankStatementAllocationStore store, BankStatementAllocationQuery query) {
        return query.apply(store.list());
    }
}
