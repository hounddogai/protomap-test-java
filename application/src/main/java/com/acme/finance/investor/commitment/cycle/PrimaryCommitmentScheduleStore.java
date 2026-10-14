package com.acme.finance.investor.commitment.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps primary commitment schedules by code. */
public interface PrimaryCommitmentScheduleStore {
    Optional<PrimaryCommitmentSchedule> find(String code);

    void save(PrimaryCommitmentSchedule item);

    boolean remove(String code);

    List<PrimaryCommitmentSchedule> list();
}
