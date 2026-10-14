package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateProposalStores {
    private TemplateProposalStores() {}

    public static TemplateProposalStore newMemoryTemplateProposalStore() {
        return new MemoryTemplateProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateProposalStore newCachedTemplateProposalStore(TemplateProposalStore inner, int ttl, Clock clock) {
        return new CachedTemplateProposalStore(inner, Caches.<TemplateProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TemplateProposal> findTemplateProposals(TemplateProposalStore store, TemplateProposalQuery query) {
        return query.apply(store.list());
    }
}
