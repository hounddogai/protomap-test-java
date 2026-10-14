package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return proposals by code. */
public interface StatutoryReturnProposalStore {
    Optional<StatutoryReturnProposal> find(String code);

    void save(StatutoryReturnProposal item);

    boolean remove(String code);

    List<StatutoryReturnProposal> list();
}
