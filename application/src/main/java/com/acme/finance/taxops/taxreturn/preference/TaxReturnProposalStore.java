package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;
import java.util.Optional;

/** Keeps tax return proposals by code. */
public interface TaxReturnProposalStore {
    Optional<TaxReturnProposal> find(String code);

    void save(TaxReturnProposal item);

    boolean remove(String code);

    List<TaxReturnProposal> list();
}
