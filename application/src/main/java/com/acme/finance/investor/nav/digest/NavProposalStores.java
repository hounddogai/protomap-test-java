package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavProposalStores {
    private NavProposalStores() {}

    public static NavProposalStore newMemoryNavProposalStore() {
        return new MemoryNavProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavProposalStore newCachedNavProposalStore(NavProposalStore inner, int ttl, Clock clock) {
        return new CachedNavProposalStore(inner, Caches.<NavProposal>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavProposal> findNavProposals(NavProposalStore store, NavProposalQuery query) {
        return query.apply(store.list());
    }
}
