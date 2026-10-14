package com.acme.finance.investor.nav.digest;

import java.util.List;
import java.util.Optional;

/** Keeps nav proposals by code. */
public interface NavProposalStore {
    Optional<NavProposal> find(String code);

    void save(NavProposal item);

    boolean remove(String code);

    List<NavProposal> list();
}
