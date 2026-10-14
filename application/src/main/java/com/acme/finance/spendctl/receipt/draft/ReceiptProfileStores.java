package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptProfileStores {
    private ReceiptProfileStores() {}

    public static ReceiptProfileStore newMemoryReceiptProfileStore() {
        return new MemoryReceiptProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptProfileStore newCachedReceiptProfileStore(ReceiptProfileStore inner, int ttl, Clock clock) {
        return new CachedReceiptProfileStore(inner, Caches.<ReceiptProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ReceiptProfile> findReceiptProfiles(ReceiptProfileStore store, ReceiptProfileQuery query) {
        return query.apply(store.list());
    }
}
