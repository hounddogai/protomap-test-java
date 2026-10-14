package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionPreferenceStores {
    private CashPositionPreferenceStores() {}

    public static CashPositionPreferenceStore newMemoryCashPositionPreferenceStore() {
        return new MemoryCashPositionPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionPreferenceStore newCachedCashPositionPreferenceStore(CashPositionPreferenceStore inner, int ttl, Clock clock) {
        return new CachedCashPositionPreferenceStore(
                inner,
                Caches.<CashPositionPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionPreference> findCashPositionPreferences(CashPositionPreferenceStore store, CashPositionPreferenceQuery query) {
        return query.apply(store.list());
    }
}
