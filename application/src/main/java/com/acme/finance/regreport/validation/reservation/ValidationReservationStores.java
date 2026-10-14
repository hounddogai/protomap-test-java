package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationReservationStores {
    private ValidationReservationStores() {}

    public static ValidationReservationStore newMemoryValidationReservationStore() {
        return new MemoryValidationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationReservationStore newCachedValidationReservationStore(ValidationReservationStore inner, int ttl, Clock clock) {
        return new CachedValidationReservationStore(
                inner,
                Caches.<ValidationReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ValidationReservation> findValidationReservations(ValidationReservationStore store, ValidationReservationQuery query) {
        return query.apply(store.list());
    }
}
