package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryTemplateNoticeStores {
    private PrimaryTemplateNoticeStores() {}

    public static PrimaryTemplateNoticeStore newMemoryPrimaryTemplateNoticeStore() {
        return new MemoryPrimaryTemplateNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryTemplateNoticeStore newCachedPrimaryTemplateNoticeStore(PrimaryTemplateNoticeStore inner, int ttl, Clock clock) {
        return new CachedPrimaryTemplateNoticeStore(
                inner,
                Caches.<PrimaryTemplateNotice>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryTemplateNotice> findPrimaryTemplateNotices(PrimaryTemplateNoticeStore store, PrimaryTemplateNoticeQuery query) {
        return query.apply(store.list());
    }
}
