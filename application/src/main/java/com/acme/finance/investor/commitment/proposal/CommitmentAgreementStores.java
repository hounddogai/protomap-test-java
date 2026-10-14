package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentAgreementStores {
    private CommitmentAgreementStores() {}

    public static CommitmentAgreementStore newMemoryCommitmentAgreementStore() {
        return new MemoryCommitmentAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentAgreementStore newCachedCommitmentAgreementStore(CommitmentAgreementStore inner, int ttl, Clock clock) {
        return new CachedCommitmentAgreementStore(inner, Caches.<CommitmentAgreement>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CommitmentAgreement> findCommitmentAgreements(CommitmentAgreementStore store, CommitmentAgreementQuery query) {
        return query.apply(store.list());
    }
}
