package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationTemplateStores {
    private EliminationTemplateStores() {}

    public static EliminationTemplateStore newMemoryEliminationTemplateStore() {
        return new MemoryEliminationTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationTemplateStore newCachedEliminationTemplateStore(EliminationTemplateStore inner, int ttl, Clock clock) {
        return new CachedEliminationTemplateStore(
                inner,
                Caches.<EliminationTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<EliminationTemplate> findEliminationTemplates(EliminationTemplateStore store, EliminationTemplateQuery query) {
        return query.apply(store.list());
    }
}
