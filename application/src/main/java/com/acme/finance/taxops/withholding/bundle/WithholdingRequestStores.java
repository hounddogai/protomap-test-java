package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingRequestStores {
    private WithholdingRequestStores() {}

    public static WithholdingRequestStore newMemoryWithholdingRequestStore() {
        return new MemoryWithholdingRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingRequestStore newCachedWithholdingRequestStore(WithholdingRequestStore inner, int ttl, Clock clock) {
        return new CachedWithholdingRequestStore(inner, Caches.<WithholdingRequest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<WithholdingRequest> findWithholdingRequests(WithholdingRequestStore store, WithholdingRequestQuery query) {
        return query.apply(store.list());
    }
}
