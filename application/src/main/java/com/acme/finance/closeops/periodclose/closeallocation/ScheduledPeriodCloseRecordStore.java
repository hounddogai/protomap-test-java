package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled period close records by code. */
public interface ScheduledPeriodCloseRecordStore {
    Optional<ScheduledPeriodCloseRecord> find(String code);

    void save(ScheduledPeriodCloseRecord item);

    boolean remove(String code);

    List<ScheduledPeriodCloseRecord> list();
}
