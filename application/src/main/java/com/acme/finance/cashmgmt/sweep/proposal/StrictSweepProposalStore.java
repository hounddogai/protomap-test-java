package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps strict sweep proposals by code. */
public interface StrictSweepProposalStore {
    Optional<StrictSweepProposal> find(String code);

    void save(StrictSweepProposal item);

    boolean remove(String code);

    List<StrictSweepProposal> list();
}
