package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps schedule proposals by code. */
public interface ScheduleProposalStore {
    Optional<ScheduleProposal> find(String code);

    void save(ScheduleProposal item);

    boolean remove(String code);

    List<ScheduleProposal> list();
}
