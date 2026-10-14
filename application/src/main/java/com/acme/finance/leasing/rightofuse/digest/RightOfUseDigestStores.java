package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseDigestStores {
    private RightOfUseDigestStores() {}

    public static RightOfUseDigestStore newMemoryRightOfUseDigestStore() {
        return new MemoryRightOfUseDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseDigestStore newCachedRightOfUseDigestStore(RightOfUseDigestStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseDigestStore(inner, Caches.<RightOfUseDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseDigest> findRightOfUseDigests(RightOfUseDigestStore store, RightOfUseDigestQuery query) {
        return query.apply(store.list());
    }
}
