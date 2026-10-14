package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateAssignmentStores {
    private TemplateAssignmentStores() {}

    public static TemplateAssignmentStore newMemoryTemplateAssignmentStore() {
        return new MemoryTemplateAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateAssignmentStore newCachedTemplateAssignmentStore(TemplateAssignmentStore inner, int ttl, Clock clock) {
        return new CachedTemplateAssignmentStore(inner, Caches.<TemplateAssignment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateAssignment> findTemplateAssignments(TemplateAssignmentStore store, TemplateAssignmentQuery query) {
        return query.apply(store.list());
    }
}
