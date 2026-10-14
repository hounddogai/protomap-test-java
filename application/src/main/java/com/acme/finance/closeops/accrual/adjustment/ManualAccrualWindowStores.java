package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualAccrualWindowStores {
    private ManualAccrualWindowStores() {}

    public static ManualAccrualWindowStore newMemoryManualAccrualWindowStore() {
        return new MemoryManualAccrualWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualAccrualWindowStore newCachedManualAccrualWindowStore(ManualAccrualWindowStore inner, int ttl, Clock clock) {
        return new CachedManualAccrualWindowStore(
                inner,
                Caches.<ManualAccrualWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualAccrualWindow> findManualAccrualWindows(ManualAccrualWindowStore store, ManualAccrualWindowQuery query) {
        return query.apply(store.list());
    }
}
