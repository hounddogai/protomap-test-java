package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled period close claims by code. */
public interface ScheduledPeriodCloseClaimStore {
    Optional<ScheduledPeriodCloseClaim> find(String code);

    void save(ScheduledPeriodCloseClaim item);

    boolean remove(String code);

    List<ScheduledPeriodCloseClaim> list();
}
