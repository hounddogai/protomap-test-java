package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotRequestStores {
    private TaxLotRequestStores() {}

    public static TaxLotRequestStore newMemoryTaxLotRequestStore() {
        return new MemoryTaxLotRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotRequestStore newCachedTaxLotRequestStore(TaxLotRequestStore inner, int ttl, Clock clock) {
        return new CachedTaxLotRequestStore(inner, Caches.<TaxLotRequest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotRequest> findTaxLotRequests(TaxLotRequestStore store, TaxLotRequestQuery query) {
        return query.apply(store.list());
    }
}
