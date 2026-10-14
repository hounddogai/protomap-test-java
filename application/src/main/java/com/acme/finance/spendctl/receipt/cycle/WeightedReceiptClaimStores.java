package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedReceiptClaimStores {
    private WeightedReceiptClaimStores() {}

    public static WeightedReceiptClaimStore newMemoryWeightedReceiptClaimStore() {
        return new MemoryWeightedReceiptClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedReceiptClaimStore newCachedWeightedReceiptClaimStore(WeightedReceiptClaimStore inner, int ttl, Clock clock) {
        return new CachedWeightedReceiptClaimStore(
                inner,
                Caches.<WeightedReceiptClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedReceiptClaim> findWeightedReceiptClaims(WeightedReceiptClaimStore store, WeightedReceiptClaimQuery query) {
        return query.apply(store.list());
    }
}
