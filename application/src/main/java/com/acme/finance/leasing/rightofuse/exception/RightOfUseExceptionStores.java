package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseExceptionStores {
    private RightOfUseExceptionStores() {}

    public static RightOfUseExceptionStore newMemoryRightOfUseExceptionStore() {
        return new MemoryRightOfUseExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseExceptionStore newCachedRightOfUseExceptionStore(RightOfUseExceptionStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseExceptionStore(
                inner,
                Caches.<RightOfUseException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RightOfUseException> findRightOfUseExceptions(RightOfUseExceptionStore store, RightOfUseExceptionQuery query) {
        return query.apply(store.list());
    }
}
