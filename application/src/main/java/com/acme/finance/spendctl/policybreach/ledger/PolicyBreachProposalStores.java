package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachProposalStores {
    private PolicyBreachProposalStores() {}

    public static PolicyBreachProposalStore newMemoryPolicyBreachProposalStore() {
        return new MemoryPolicyBreachProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachProposalStore newCachedPolicyBreachProposalStore(PolicyBreachProposalStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachProposalStore(
                inner,
                Caches.<PolicyBreachProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachProposal> findPolicyBreachProposals(PolicyBreachProposalStore store, PolicyBreachProposalQuery query) {
        return query.apply(store.list());
    }
}
