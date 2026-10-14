package com.acme.finance.closeops.elimination.draft;

import java.util.List;
import java.util.Optional;

/** Keeps capped elimination proposals by code. */
public interface CappedEliminationProposalStore {
    Optional<CappedEliminationProposal> find(String code);

    void save(CappedEliminationProposal item);

    boolean remove(String code);

    List<CappedEliminationProposal> list();
}
