package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictWithholdingProfileStores {
    private StrictWithholdingProfileStores() {}

    public static StrictWithholdingProfileStore newMemoryStrictWithholdingProfileStore() {
        return new MemoryStrictWithholdingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictWithholdingProfileStore newCachedStrictWithholdingProfileStore(StrictWithholdingProfileStore inner, int ttl, Clock clock) {
        return new CachedStrictWithholdingProfileStore(
                inner,
                Caches.<StrictWithholdingProfile>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictWithholdingProfile> findStrictWithholdingProfiles(StrictWithholdingProfileStore store, StrictWithholdingProfileQuery query) {
        return query.apply(store.list());
    }
}
