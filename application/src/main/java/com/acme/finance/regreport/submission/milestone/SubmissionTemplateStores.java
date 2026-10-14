package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionTemplateStores {
    private SubmissionTemplateStores() {}

    public static SubmissionTemplateStore newMemorySubmissionTemplateStore() {
        return new MemorySubmissionTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionTemplateStore newCachedSubmissionTemplateStore(SubmissionTemplateStore inner, int ttl, Clock clock) {
        return new CachedSubmissionTemplateStore(inner, Caches.<SubmissionTemplate>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionTemplate> findSubmissionTemplates(SubmissionTemplateStore store, SubmissionTemplateQuery query) {
        return query.apply(store.list());
    }
}
