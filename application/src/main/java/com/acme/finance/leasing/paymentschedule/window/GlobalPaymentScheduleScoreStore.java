package com.acme.finance.leasing.paymentschedule.window;

import java.util.List;
import java.util.Optional;

/** Keeps global payment schedule scores by code. */
public interface GlobalPaymentScheduleScoreStore {
    Optional<GlobalPaymentScheduleScore> find(String code);

    void save(GlobalPaymentScheduleScore item);

    boolean remove(String code);

    List<GlobalPaymentScheduleScore> list();
}
