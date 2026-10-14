package com.acme.finance.leasing.amortization.draft;

import java.util.List;
import java.util.Optional;

/** Keeps amortization schedules by code. */
public interface AmortizationScheduleStore {
    Optional<AmortizationSchedule> find(String code);

    void save(AmortizationSchedule item);

    boolean remove(String code);

    List<AmortizationSchedule> list();
}
