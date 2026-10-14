package com.acme.finance.investor.nav.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps legacy nav proposals by code. */
public interface LegacyNavProposalStore {
    Optional<LegacyNavProposal> find(String code);

    void save(LegacyNavProposal item);

    boolean remove(String code);

    List<LegacyNavProposal> list();
}
