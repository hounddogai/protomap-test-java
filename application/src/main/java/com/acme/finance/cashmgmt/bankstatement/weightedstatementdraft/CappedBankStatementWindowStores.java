package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedBankStatementWindowStores {
    private CappedBankStatementWindowStores() {}

    public static CappedBankStatementWindowStore newMemoryCappedBankStatementWindowStore() {
        return new MemoryCappedBankStatementWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedBankStatementWindowStore newCachedCappedBankStatementWindowStore(CappedBankStatementWindowStore inner, int ttl, Clock clock) {
        return new CachedCappedBankStatementWindowStore(
                inner,
                Caches.<CappedBankStatementWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedBankStatementWindow> findCappedBankStatementWindows(CappedBankStatementWindowStore store, CappedBankStatementWindowQuery query) {
        return query.apply(store.list());
    }
}
