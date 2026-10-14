package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCommitmentProposalStores {
    private GlobalCommitmentProposalStores() {}

    public static GlobalCommitmentProposalStore newMemoryGlobalCommitmentProposalStore() {
        return new MemoryGlobalCommitmentProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCommitmentProposalStore newCachedGlobalCommitmentProposalStore(GlobalCommitmentProposalStore inner, int ttl, Clock clock) {
        return new CachedGlobalCommitmentProposalStore(
                inner,
                Caches.<GlobalCommitmentProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCommitmentProposal> findGlobalCommitmentProposals(GlobalCommitmentProposalStore store, GlobalCommitmentProposalQuery query) {
        return query.apply(store.list());
    }
}
