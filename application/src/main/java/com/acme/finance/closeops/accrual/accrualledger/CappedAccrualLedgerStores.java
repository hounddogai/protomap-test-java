package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAccrualLedgerStores {
    private CappedAccrualLedgerStores() {}

    public static CappedAccrualLedgerStore newMemoryCappedAccrualLedgerStore() {
        return new MemoryCappedAccrualLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAccrualLedgerStore newCachedCappedAccrualLedgerStore(CappedAccrualLedgerStore inner, int ttl, Clock clock) {
        return new CachedCappedAccrualLedgerStore(
                inner,
                Caches.<CappedAccrualLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedAccrualLedger> findCappedAccrualLedgers(CappedAccrualLedgerStore store, CappedAccrualLedgerQuery query) {
        return query.apply(store.list());
    }
}
