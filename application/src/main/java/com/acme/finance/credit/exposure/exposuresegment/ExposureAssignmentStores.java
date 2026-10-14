package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureAssignmentStores {
    private ExposureAssignmentStores() {}

    public static ExposureAssignmentStore newMemoryExposureAssignmentStore() {
        return new MemoryExposureAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureAssignmentStore newCachedExposureAssignmentStore(ExposureAssignmentStore inner, int ttl, Clock clock) {
        return new CachedExposureAssignmentStore(inner, Caches.<ExposureAssignment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ExposureAssignment> findExposureAssignments(ExposureAssignmentStore store, ExposureAssignmentQuery query) {
        return query.apply(store.list());
    }
}
