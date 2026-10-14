package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPaymentScheduleManifestStores {
    private FallbackPaymentScheduleManifestStores() {}

    public static FallbackPaymentScheduleManifestStore newMemoryFallbackPaymentScheduleManifestStore() {
        return new MemoryFallbackPaymentScheduleManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPaymentScheduleManifestStore newCachedFallbackPaymentScheduleManifestStore(FallbackPaymentScheduleManifestStore inner, int ttl, Clock clock) {
        return new CachedFallbackPaymentScheduleManifestStore(
                inner,
                Caches.<FallbackPaymentScheduleManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPaymentScheduleManifest> findFallbackPaymentScheduleManifests(FallbackPaymentScheduleManifestStore store, FallbackPaymentScheduleManifestQuery query) {
        return query.apply(store.list());
    }
}
