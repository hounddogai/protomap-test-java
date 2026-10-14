package com.acme.finance.investor.nav.claim;

import java.util.List;
import java.util.Optional;

/** Keeps tiered nav proposals by code. */
public interface TieredNavProposalStore {
    Optional<TieredNavProposal> find(String code);

    void save(TieredNavProposal item);

    boolean remove(String code);

    List<TieredNavProposal> list();
}
