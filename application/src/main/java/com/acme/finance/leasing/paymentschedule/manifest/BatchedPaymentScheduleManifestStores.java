package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPaymentScheduleManifestStores {
    private BatchedPaymentScheduleManifestStores() {}

    public static BatchedPaymentScheduleManifestStore newMemoryBatchedPaymentScheduleManifestStore() {
        return new MemoryBatchedPaymentScheduleManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPaymentScheduleManifestStore newCachedBatchedPaymentScheduleManifestStore(BatchedPaymentScheduleManifestStore inner, int ttl, Clock clock) {
        return new CachedBatchedPaymentScheduleManifestStore(
                inner,
                Caches.<BatchedPaymentScheduleManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPaymentScheduleManifest> findBatchedPaymentScheduleManifests(BatchedPaymentScheduleManifestStore store, BatchedPaymentScheduleManifestQuery query) {
        return query.apply(store.list());
    }
}
