package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictCommitmentProposalStores {
    private StrictCommitmentProposalStores() {}

    public static StrictCommitmentProposalStore newMemoryStrictCommitmentProposalStore() {
        return new MemoryStrictCommitmentProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictCommitmentProposalStore newCachedStrictCommitmentProposalStore(StrictCommitmentProposalStore inner, int ttl, Clock clock) {
        return new CachedStrictCommitmentProposalStore(
                inner,
                Caches.<StrictCommitmentProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictCommitmentProposal> findStrictCommitmentProposals(StrictCommitmentProposalStore store, StrictCommitmentProposalQuery query) {
        return query.apply(store.list());
    }
}
