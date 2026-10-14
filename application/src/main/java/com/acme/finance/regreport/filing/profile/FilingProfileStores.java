package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingProfileStores {
    private FilingProfileStores() {}

    public static FilingProfileStore newMemoryFilingProfileStore() {
        return new MemoryFilingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingProfileStore newCachedFilingProfileStore(FilingProfileStore inner, int ttl, Clock clock) {
        return new CachedFilingProfileStore(inner, Caches.<FilingProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingProfile> findFilingProfiles(FilingProfileStore store, FilingProfileQuery query) {
        return query.apply(store.list());
    }
}
