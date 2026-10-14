package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementWindowStores {
    private BankStatementWindowStores() {}

    public static BankStatementWindowStore newMemoryBankStatementWindowStore() {
        return new MemoryBankStatementWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementWindowStore newCachedBankStatementWindowStore(BankStatementWindowStore inner, int ttl, Clock clock) {
        return new CachedBankStatementWindowStore(
                inner,
                Caches.<BankStatementWindow>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BankStatementWindow> findBankStatementWindows(BankStatementWindowStore store, BankStatementWindowQuery query) {
        return query.apply(store.list());
    }
}
