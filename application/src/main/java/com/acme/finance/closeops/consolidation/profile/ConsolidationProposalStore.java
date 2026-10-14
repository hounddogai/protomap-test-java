package com.acme.finance.closeops.consolidation.profile;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation proposals by code. */
public interface ConsolidationProposalStore {
    Optional<ConsolidationProposal> find(String code);

    void save(ConsolidationProposal item);

    boolean remove(String code);

    List<ConsolidationProposal> list();
}
