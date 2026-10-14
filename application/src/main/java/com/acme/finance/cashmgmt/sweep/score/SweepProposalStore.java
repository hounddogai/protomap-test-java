package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;
import java.util.Optional;

/** Keeps sweep proposals by code. */
public interface SweepProposalStore {
    Optional<SweepProposal> find(String code);

    void save(SweepProposal item);

    boolean remove(String code);

    List<SweepProposal> list();
}
