package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryTaxReturnProfileStores {
    private PrimaryTaxReturnProfileStores() {}

    public static PrimaryTaxReturnProfileStore newMemoryPrimaryTaxReturnProfileStore() {
        return new MemoryPrimaryTaxReturnProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryTaxReturnProfileStore newCachedPrimaryTaxReturnProfileStore(PrimaryTaxReturnProfileStore inner, int ttl, Clock clock) {
        return new CachedPrimaryTaxReturnProfileStore(
                inner,
                Caches.<PrimaryTaxReturnProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryTaxReturnProfile> findPrimaryTaxReturnProfiles(PrimaryTaxReturnProfileStore store, PrimaryTaxReturnProfileQuery query) {
        return query.apply(store.list());
    }
}
