package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateReservationStores {
    private TemplateReservationStores() {}

    public static TemplateReservationStore newMemoryTemplateReservationStore() {
        return new MemoryTemplateReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateReservationStore newCachedTemplateReservationStore(TemplateReservationStore inner, int ttl, Clock clock) {
        return new CachedTemplateReservationStore(
                inner,
                Caches.<TemplateReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TemplateReservation> findTemplateReservations(TemplateReservationStore store, TemplateReservationQuery query) {
        return query.apply(store.list());
    }
}
