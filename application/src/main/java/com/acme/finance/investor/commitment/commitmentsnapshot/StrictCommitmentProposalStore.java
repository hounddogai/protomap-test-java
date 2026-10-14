package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps strict commitment proposals by code. */
public interface StrictCommitmentProposalStore {
    Optional<StrictCommitmentProposal> find(String code);

    void save(StrictCommitmentProposal item);

    boolean remove(String code);

    List<StrictCommitmentProposal> list();
}
