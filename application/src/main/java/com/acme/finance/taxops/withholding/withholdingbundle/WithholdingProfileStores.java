package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingProfileStores {
    private WithholdingProfileStores() {}

    public static WithholdingProfileStore newMemoryWithholdingProfileStore() {
        return new MemoryWithholdingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingProfileStore newCachedWithholdingProfileStore(WithholdingProfileStore inner, int ttl, Clock clock) {
        return new CachedWithholdingProfileStore(inner, Caches.<WithholdingProfile>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingProfile> findWithholdingProfiles(WithholdingProfileStore store, WithholdingProfileQuery query) {
        return query.apply(store.list());
    }
}
