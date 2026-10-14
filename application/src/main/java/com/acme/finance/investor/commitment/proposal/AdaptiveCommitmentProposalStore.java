package com.acme.finance.investor.commitment.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive commitment proposals by code. */
public interface AdaptiveCommitmentProposalStore {
    Optional<AdaptiveCommitmentProposal> find(String code);

    void save(AdaptiveCommitmentProposal item);

    boolean remove(String code);

    List<AdaptiveCommitmentProposal> list();
}
