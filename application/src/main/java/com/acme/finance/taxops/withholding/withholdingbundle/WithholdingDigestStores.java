package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingDigestStores {
    private WithholdingDigestStores() {}

    public static WithholdingDigestStore newMemoryWithholdingDigestStore() {
        return new MemoryWithholdingDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingDigestStore newCachedWithholdingDigestStore(WithholdingDigestStore inner, int ttl, Clock clock) {
        return new CachedWithholdingDigestStore(inner, Caches.<WithholdingDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<WithholdingDigest> findWithholdingDigests(WithholdingDigestStore store, WithholdingDigestQuery query) {
        return query.apply(store.list());
    }
}
