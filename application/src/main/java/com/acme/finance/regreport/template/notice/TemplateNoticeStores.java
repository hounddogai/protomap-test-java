package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateNoticeStores {
    private TemplateNoticeStores() {}

    public static TemplateNoticeStore newMemoryTemplateNoticeStore() {
        return new MemoryTemplateNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateNoticeStore newCachedTemplateNoticeStore(TemplateNoticeStore inner, int ttl, Clock clock) {
        return new CachedTemplateNoticeStore(inner, Caches.<TemplateNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TemplateNotice> findTemplateNotices(TemplateNoticeStore store, TemplateNoticeQuery query) {
        return query.apply(store.list());
    }
}
