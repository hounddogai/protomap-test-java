package com.acme.finance.closeops.elimination.quota;

import java.util.List;
import java.util.Optional;

/** Keeps elimination proposals by code. */
public interface EliminationProposalStore {
    Optional<EliminationProposal> find(String code);

    void save(EliminationProposal item);

    boolean remove(String code);

    List<EliminationProposal> list();
}
