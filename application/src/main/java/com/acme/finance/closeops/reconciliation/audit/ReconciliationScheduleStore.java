package com.acme.finance.closeops.reconciliation.audit;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation schedules by code. */
public interface ReconciliationScheduleStore {
    Optional<ReconciliationSchedule> find(String code);

    void save(ReconciliationSchedule item);

    boolean remove(String code);

    List<ReconciliationSchedule> list();
}
