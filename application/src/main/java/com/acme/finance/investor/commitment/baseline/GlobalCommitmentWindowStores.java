package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCommitmentWindowStores {
    private GlobalCommitmentWindowStores() {}

    public static GlobalCommitmentWindowStore newMemoryGlobalCommitmentWindowStore() {
        return new MemoryGlobalCommitmentWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCommitmentWindowStore newCachedGlobalCommitmentWindowStore(GlobalCommitmentWindowStore inner, int ttl, Clock clock) {
        return new CachedGlobalCommitmentWindowStore(
                inner,
                Caches.<GlobalCommitmentWindow>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCommitmentWindow> findGlobalCommitmentWindows(GlobalCommitmentWindowStore store, GlobalCommitmentWindowQuery query) {
        return query.apply(store.list());
    }
}
