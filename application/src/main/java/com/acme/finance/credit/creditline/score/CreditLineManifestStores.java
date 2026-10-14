package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineManifestStores {
    private CreditLineManifestStores() {}

    public static CreditLineManifestStore newMemoryCreditLineManifestStore() {
        return new MemoryCreditLineManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineManifestStore newCachedCreditLineManifestStore(CreditLineManifestStore inner, int ttl, Clock clock) {
        return new CachedCreditLineManifestStore(inner, Caches.<CreditLineManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineManifest> findCreditLineManifests(CreditLineManifestStore store, CreditLineManifestQuery query) {
        return query.apply(store.list());
    }
}
