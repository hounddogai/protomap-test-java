package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCommitmentProposalStores {
    private AdaptiveCommitmentProposalStores() {}

    public static AdaptiveCommitmentProposalStore newMemoryAdaptiveCommitmentProposalStore() {
        return new MemoryAdaptiveCommitmentProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCommitmentProposalStore newCachedAdaptiveCommitmentProposalStore(AdaptiveCommitmentProposalStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCommitmentProposalStore(
                inner,
                Caches.<AdaptiveCommitmentProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCommitmentProposal> findAdaptiveCommitmentProposals(AdaptiveCommitmentProposalStore store, AdaptiveCommitmentProposalQuery query) {
        return query.apply(store.list());
    }
}
