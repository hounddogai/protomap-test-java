package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateRuleStores {
    private TemplateRuleStores() {}

    public static TemplateRuleStore newMemoryTemplateRuleStore() {
        return new MemoryTemplateRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateRuleStore newCachedTemplateRuleStore(TemplateRuleStore inner, int ttl, Clock clock) {
        return new CachedTemplateRuleStore(inner, Caches.<TemplateRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TemplateRule> findTemplateRules(TemplateRuleStore store, TemplateRuleQuery query) {
        return query.apply(store.list());
    }
}
