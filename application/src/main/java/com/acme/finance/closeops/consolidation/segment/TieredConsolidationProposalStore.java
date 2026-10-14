package com.acme.finance.closeops.consolidation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps tiered consolidation proposals by code. */
public interface TieredConsolidationProposalStore {
    Optional<TieredConsolidationProposal> find(String code);

    void save(TieredConsolidationProposal item);

    boolean remove(String code);

    List<TieredConsolidationProposal> list();
}
