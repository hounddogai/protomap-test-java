package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledAccrualDigestStores {
    private ScheduledAccrualDigestStores() {}

    public static ScheduledAccrualDigestStore newMemoryScheduledAccrualDigestStore() {
        return new MemoryScheduledAccrualDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledAccrualDigestStore newCachedScheduledAccrualDigestStore(ScheduledAccrualDigestStore inner, int ttl, Clock clock) {
        return new CachedScheduledAccrualDigestStore(
                inner,
                Caches.<ScheduledAccrualDigest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledAccrualDigest> findScheduledAccrualDigests(ScheduledAccrualDigestStore store, ScheduledAccrualDigestQuery query) {
        return query.apply(store.list());
    }
}
