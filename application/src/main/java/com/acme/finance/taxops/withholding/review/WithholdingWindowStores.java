package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingWindowStores {
    private WithholdingWindowStores() {}

    public static WithholdingWindowStore newMemoryWithholdingWindowStore() {
        return new MemoryWithholdingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingWindowStore newCachedWithholdingWindowStore(WithholdingWindowStore inner, int ttl, Clock clock) {
        return new CachedWithholdingWindowStore(inner, Caches.<WithholdingWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<WithholdingWindow> findWithholdingWindows(WithholdingWindowStore store, WithholdingWindowQuery query) {
        return query.apply(store.list());
    }
}
