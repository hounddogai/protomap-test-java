package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotDigestStores {
    private TaxLotDigestStores() {}

    public static TaxLotDigestStore newMemoryTaxLotDigestStore() {
        return new MemoryTaxLotDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotDigestStore newCachedTaxLotDigestStore(TaxLotDigestStore inner, int ttl, Clock clock) {
        return new CachedTaxLotDigestStore(inner, Caches.<TaxLotDigest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxLotDigest> findTaxLotDigests(TaxLotDigestStore store, TaxLotDigestQuery query) {
        return query.apply(store.list());
    }
}
