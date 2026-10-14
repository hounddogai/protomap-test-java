package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled payment schedule scores by code. */
public interface ScheduledPaymentScheduleScoreStore {
    Optional<ScheduledPaymentScheduleScore> find(String code);

    void save(ScheduledPaymentScheduleScore item);

    boolean remove(String code);

    List<ScheduledPaymentScheduleScore> list();
}
