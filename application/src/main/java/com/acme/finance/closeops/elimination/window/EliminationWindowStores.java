package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationWindowStores {
    private EliminationWindowStores() {}

    public static EliminationWindowStore newMemoryEliminationWindowStore() {
        return new MemoryEliminationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationWindowStore newCachedEliminationWindowStore(EliminationWindowStore inner, int ttl, Clock clock) {
        return new CachedEliminationWindowStore(inner, Caches.<EliminationWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<EliminationWindow> findEliminationWindows(EliminationWindowStore store, EliminationWindowQuery query) {
        return query.apply(store.list());
    }
}
