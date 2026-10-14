package com.acme.finance.leasing.paymentschedule.score;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule scores by code. */
public interface PaymentScheduleScoreStore {
    Optional<PaymentScheduleScore> find(String code);

    void save(PaymentScheduleScore item);

    boolean remove(String code);

    List<PaymentScheduleScore> list();
}
