package com.acme.finance.taxops.taxlot.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotProfileStores {
    private TaxLotProfileStores() {}

    public static TaxLotProfileStore newMemoryTaxLotProfileStore() {
        return new MemoryTaxLotProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotProfileStore newCachedTaxLotProfileStore(TaxLotProfileStore inner, int ttl, Clock clock) {
        return new CachedTaxLotProfileStore(inner, Caches.<TaxLotProfile>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotProfile> findTaxLotProfiles(TaxLotProfileStore store, TaxLotProfileQuery query) {
        return query.apply(store.list());
    }
}
