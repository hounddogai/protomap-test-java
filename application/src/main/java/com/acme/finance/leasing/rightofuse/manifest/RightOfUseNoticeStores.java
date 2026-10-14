package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseNoticeStores {
    private RightOfUseNoticeStores() {}

    public static RightOfUseNoticeStore newMemoryRightOfUseNoticeStore() {
        return new MemoryRightOfUseNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseNoticeStore newCachedRightOfUseNoticeStore(RightOfUseNoticeStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseNoticeStore(inner, Caches.<RightOfUseNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseNotice> findRightOfUseNotices(RightOfUseNoticeStore store, RightOfUseNoticeQuery query) {
        return query.apply(store.list());
    }
}
