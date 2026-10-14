package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotPreferenceStores {
    private TaxLotPreferenceStores() {}

    public static TaxLotPreferenceStore newMemoryTaxLotPreferenceStore() {
        return new MemoryTaxLotPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotPreferenceStore newCachedTaxLotPreferenceStore(TaxLotPreferenceStore inner, int ttl, Clock clock) {
        return new CachedTaxLotPreferenceStore(inner, Caches.<TaxLotPreference>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotPreference> findTaxLotPreferences(TaxLotPreferenceStore store, TaxLotPreferenceQuery query) {
        return query.apply(store.list());
    }
}
