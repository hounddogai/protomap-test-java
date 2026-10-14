package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedNexusProfileStores {
    private CappedNexusProfileStores() {}

    public static CappedNexusProfileStore newMemoryCappedNexusProfileStore() {
        return new MemoryCappedNexusProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedNexusProfileStore newCachedCappedNexusProfileStore(CappedNexusProfileStore inner, int ttl, Clock clock) {
        return new CachedCappedNexusProfileStore(inner, Caches.<CappedNexusProfile>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CappedNexusProfile> findCappedNexusProfiles(CappedNexusProfileStore store, CappedNexusProfileQuery query) {
        return query.apply(store.list());
    }
}
