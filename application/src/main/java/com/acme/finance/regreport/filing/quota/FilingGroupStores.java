package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingGroupStores {
    private FilingGroupStores() {}

    public static FilingGroupStore newMemoryFilingGroupStore() {
        return new MemoryFilingGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingGroupStore newCachedFilingGroupStore(FilingGroupStore inner, int ttl, Clock clock) {
        return new CachedFilingGroupStore(inner, Caches.<FilingGroup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingGroup> findFilingGroups(FilingGroupStore store, FilingGroupQuery query) {
        return query.apply(store.list());
    }
}
