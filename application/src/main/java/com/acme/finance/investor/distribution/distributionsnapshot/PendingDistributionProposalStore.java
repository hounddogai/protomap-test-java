package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps pending distribution proposals by code. */
public interface PendingDistributionProposalStore {
    Optional<PendingDistributionProposal> find(String code);

    void save(PendingDistributionProposal item);

    boolean remove(String code);

    List<PendingDistributionProposal> list();
}
