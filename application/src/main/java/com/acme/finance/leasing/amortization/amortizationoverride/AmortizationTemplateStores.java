package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationTemplateStores {
    private AmortizationTemplateStores() {}

    public static AmortizationTemplateStore newMemoryAmortizationTemplateStore() {
        return new MemoryAmortizationTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationTemplateStore newCachedAmortizationTemplateStore(AmortizationTemplateStore inner, int ttl, Clock clock) {
        return new CachedAmortizationTemplateStore(
                inner,
                Caches.<AmortizationTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationTemplate> findAmortizationTemplates(AmortizationTemplateStore store, AmortizationTemplateQuery query) {
        return query.apply(store.list());
    }
}
