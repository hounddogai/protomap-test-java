package com.acme.finance.investor.distribution.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps primary distribution proposals by code. */
public interface PrimaryDistributionProposalStore {
    Optional<PrimaryDistributionProposal> find(String code);

    void save(PrimaryDistributionProposal item);

    boolean remove(String code);

    List<PrimaryDistributionProposal> list();
}
