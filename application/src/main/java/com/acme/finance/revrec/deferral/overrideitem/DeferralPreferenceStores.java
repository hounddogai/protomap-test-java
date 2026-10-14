package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralPreferenceStores {
    private DeferralPreferenceStores() {}

    public static DeferralPreferenceStore newMemoryDeferralPreferenceStore() {
        return new MemoryDeferralPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralPreferenceStore newCachedDeferralPreferenceStore(DeferralPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDeferralPreferenceStore(inner, Caches.<DeferralPreference>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DeferralPreference> findDeferralPreferences(DeferralPreferenceStore store, DeferralPreferenceQuery query) {
        return query.apply(store.list());
    }
}
