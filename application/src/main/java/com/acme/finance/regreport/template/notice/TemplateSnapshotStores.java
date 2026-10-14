package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateSnapshotStores {
    private TemplateSnapshotStores() {}

    public static TemplateSnapshotStore newMemoryTemplateSnapshotStore() {
        return new MemoryTemplateSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateSnapshotStore newCachedTemplateSnapshotStore(TemplateSnapshotStore inner, int ttl, Clock clock) {
        return new CachedTemplateSnapshotStore(inner, Caches.<TemplateSnapshot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TemplateSnapshot> findTemplateSnapshots(TemplateSnapshotStore store, TemplateSnapshotQuery query) {
        return query.apply(store.list());
    }
}
