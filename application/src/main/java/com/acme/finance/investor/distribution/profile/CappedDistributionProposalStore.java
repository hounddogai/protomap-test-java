package com.acme.finance.investor.distribution.profile;

import java.util.List;
import java.util.Optional;

/** Keeps capped distribution proposals by code. */
public interface CappedDistributionProposalStore {
    Optional<CappedDistributionProposal> find(String code);

    void save(CappedDistributionProposal item);

    boolean remove(String code);

    List<CappedDistributionProposal> list();
}
