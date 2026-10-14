package com.acme.finance.investor.commitment.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps global commitment proposals by code. */
public interface GlobalCommitmentProposalStore {
    Optional<GlobalCommitmentProposal> find(String code);

    void save(GlobalCommitmentProposal item);

    boolean remove(String code);

    List<GlobalCommitmentProposal> list();
}
