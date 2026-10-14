package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingLedgerStores {
    private BillingLedgerStores() {}

    public static BillingLedgerStore newMemoryBillingLedgerStore() {
        return new MemoryBillingLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingLedgerStore newCachedBillingLedgerStore(BillingLedgerStore inner, int ttl, Clock clock) {
        return new CachedBillingLedgerStore(inner, Caches.<BillingLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingLedger> findBillingLedgers(BillingLedgerStore store, BillingLedgerQuery query) {
        return query.apply(store.list());
    }
}
