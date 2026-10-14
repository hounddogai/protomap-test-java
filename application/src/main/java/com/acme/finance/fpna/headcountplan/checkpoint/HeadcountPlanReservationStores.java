package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanReservationStores {
    private HeadcountPlanReservationStores() {}

    public static HeadcountPlanReservationStore newMemoryHeadcountPlanReservationStore() {
        return new MemoryHeadcountPlanReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanReservationStore newCachedHeadcountPlanReservationStore(HeadcountPlanReservationStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanReservationStore(
                inner,
                Caches.<HeadcountPlanReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanReservation> findHeadcountPlanReservations(HeadcountPlanReservationStore store, HeadcountPlanReservationQuery query) {
        return query.apply(store.list());
    }
}
