package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePricePreferenceStores {
    private StandalonePricePreferenceStores() {}

    public static StandalonePricePreferenceStore newMemoryStandalonePricePreferenceStore() {
        return new MemoryStandalonePricePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePricePreferenceStore newCachedStandalonePricePreferenceStore(StandalonePricePreferenceStore inner, int ttl, Clock clock) {
        return new CachedStandalonePricePreferenceStore(
                inner,
                Caches.<StandalonePricePreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePricePreference> findStandalonePricePreferences(StandalonePricePreferenceStore store, StandalonePricePreferenceQuery query) {
        return query.apply(store.list());
    }
}
