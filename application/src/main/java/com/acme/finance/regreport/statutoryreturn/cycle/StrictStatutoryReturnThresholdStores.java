package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictStatutoryReturnThresholdStores {
    private StrictStatutoryReturnThresholdStores() {}

    public static StrictStatutoryReturnThresholdStore newMemoryStrictStatutoryReturnThresholdStore() {
        return new MemoryStrictStatutoryReturnThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictStatutoryReturnThresholdStore newCachedStrictStatutoryReturnThresholdStore(StrictStatutoryReturnThresholdStore inner, int ttl, Clock clock) {
        return new CachedStrictStatutoryReturnThresholdStore(
                inner,
                Caches.<StrictStatutoryReturnThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictStatutoryReturnThreshold> findStrictStatutoryReturnThresholds(StrictStatutoryReturnThresholdStore store, StrictStatutoryReturnThresholdQuery query) {
        return query.apply(store.list());
    }
}
