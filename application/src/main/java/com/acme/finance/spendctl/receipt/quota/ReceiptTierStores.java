package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptTierStores {
    private ReceiptTierStores() {}

    public static ReceiptTierStore newMemoryReceiptTierStore() {
        return new MemoryReceiptTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptTierStore newCachedReceiptTierStore(ReceiptTierStore inner, int ttl, Clock clock) {
        return new CachedReceiptTierStore(inner, Caches.<ReceiptTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptTier> findReceiptTiers(ReceiptTierStore store, ReceiptTierQuery query) {
        return query.apply(store.list());
    }
}
