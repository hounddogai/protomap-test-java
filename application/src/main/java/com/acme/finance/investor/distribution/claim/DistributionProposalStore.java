package com.acme.finance.investor.distribution.claim;

import java.util.List;
import java.util.Optional;

/** Keeps distribution proposals by code. */
public interface DistributionProposalStore {
    Optional<DistributionProposal> find(String code);

    void save(DistributionProposal item);

    boolean remove(String code);

    List<DistributionProposal> list();
}
