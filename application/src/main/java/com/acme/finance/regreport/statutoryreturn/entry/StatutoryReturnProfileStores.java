package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnProfileStores {
    private StatutoryReturnProfileStores() {}

    public static StatutoryReturnProfileStore newMemoryStatutoryReturnProfileStore() {
        return new MemoryStatutoryReturnProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnProfileStore newCachedStatutoryReturnProfileStore(StatutoryReturnProfileStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnProfileStore(
                inner,
                Caches.<StatutoryReturnProfile>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnProfile> findStatutoryReturnProfiles(StatutoryReturnProfileStore store, StatutoryReturnProfileQuery query) {
        return query.apply(store.list());
    }
}
