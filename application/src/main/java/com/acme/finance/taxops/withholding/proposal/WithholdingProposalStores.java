package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingProposalStores {
    private WithholdingProposalStores() {}

    public static WithholdingProposalStore newMemoryWithholdingProposalStore() {
        return new MemoryWithholdingProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingProposalStore newCachedWithholdingProposalStore(WithholdingProposalStore inner, int ttl, Clock clock) {
        return new CachedWithholdingProposalStore(
                inner,
                Caches.<WithholdingProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingProposal> findWithholdingProposals(WithholdingProposalStore store, WithholdingProposalQuery query) {
        return query.apply(store.list());
    }
}
