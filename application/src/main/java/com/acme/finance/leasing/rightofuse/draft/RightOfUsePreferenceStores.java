package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUsePreferenceStores {
    private RightOfUsePreferenceStores() {}

    public static RightOfUsePreferenceStore newMemoryRightOfUsePreferenceStore() {
        return new MemoryRightOfUsePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUsePreferenceStore newCachedRightOfUsePreferenceStore(RightOfUsePreferenceStore inner, int ttl, Clock clock) {
        return new CachedRightOfUsePreferenceStore(
                inner,
                Caches.<RightOfUsePreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RightOfUsePreference> findRightOfUsePreferences(RightOfUsePreferenceStore store, RightOfUsePreferenceQuery query) {
        return query.apply(store.list());
    }
}
