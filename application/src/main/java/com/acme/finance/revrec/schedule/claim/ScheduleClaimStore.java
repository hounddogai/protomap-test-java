package com.acme.finance.revrec.schedule.claim;

import java.util.List;
import java.util.Optional;

/** Keeps schedule claims by code. */
public interface ScheduleClaimStore {
    Optional<ScheduleClaim> find(String code);

    void save(ScheduleClaim item);

    boolean remove(String code);

    List<ScheduleClaim> list();
}
