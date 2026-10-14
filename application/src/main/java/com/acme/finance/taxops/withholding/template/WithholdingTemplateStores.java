package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingTemplateStores {
    private WithholdingTemplateStores() {}

    public static WithholdingTemplateStore newMemoryWithholdingTemplateStore() {
        return new MemoryWithholdingTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingTemplateStore newCachedWithholdingTemplateStore(WithholdingTemplateStore inner, int ttl, Clock clock) {
        return new CachedWithholdingTemplateStore(
                inner,
                Caches.<WithholdingTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingTemplate> findWithholdingTemplates(WithholdingTemplateStore store, WithholdingTemplateQuery query) {
        return query.apply(store.list());
    }
}
