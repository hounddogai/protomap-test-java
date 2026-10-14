package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultDeferralSegmentStores {
    private DefaultDeferralSegmentStores() {}

    public static DefaultDeferralSegmentStore newMemoryDefaultDeferralSegmentStore() {
        return new MemoryDefaultDeferralSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultDeferralSegmentStore newCachedDefaultDeferralSegmentStore(DefaultDeferralSegmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultDeferralSegmentStore(
                inner,
                Caches.<DefaultDeferralSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultDeferralSegment> findDefaultDeferralSegments(DefaultDeferralSegmentStore store, DefaultDeferralSegmentQuery query) {
        return query.apply(store.list());
    }
}
