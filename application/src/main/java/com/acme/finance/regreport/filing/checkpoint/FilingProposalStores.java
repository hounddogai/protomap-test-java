package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingProposalStores {
    private FilingProposalStores() {}

    public static FilingProposalStore newMemoryFilingProposalStore() {
        return new MemoryFilingProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingProposalStore newCachedFilingProposalStore(FilingProposalStore inner, int ttl, Clock clock) {
        return new CachedFilingProposalStore(inner, Caches.<FilingProposal>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingProposal> findFilingProposals(FilingProposalStore store, FilingProposalQuery query) {
        return query.apply(store.list());
    }
}
