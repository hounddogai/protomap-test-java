package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardLedgerStores {
    private PurchaseCardLedgerStores() {}

    public static PurchaseCardLedgerStore newMemoryPurchaseCardLedgerStore() {
        return new MemoryPurchaseCardLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardLedgerStore newCachedPurchaseCardLedgerStore(PurchaseCardLedgerStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardLedgerStore(inner, Caches.<PurchaseCardLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardLedger> findPurchaseCardLedgers(PurchaseCardLedgerStore store, PurchaseCardLedgerQuery query) {
        return query.apply(store.list());
    }
}
