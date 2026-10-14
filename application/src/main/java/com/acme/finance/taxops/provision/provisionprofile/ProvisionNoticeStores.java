package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionNoticeStores {
    private ProvisionNoticeStores() {}

    public static ProvisionNoticeStore newMemoryProvisionNoticeStore() {
        return new MemoryProvisionNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionNoticeStore newCachedProvisionNoticeStore(ProvisionNoticeStore inner, int ttl, Clock clock) {
        return new CachedProvisionNoticeStore(inner, Caches.<ProvisionNotice>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionNotice> findProvisionNotices(ProvisionNoticeStore store, ProvisionNoticeQuery query) {
        return query.apply(store.list());
    }
}
