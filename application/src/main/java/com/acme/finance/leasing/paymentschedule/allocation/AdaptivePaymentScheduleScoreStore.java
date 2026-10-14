package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive payment schedule scores by code. */
public interface AdaptivePaymentScheduleScoreStore {
    Optional<AdaptivePaymentScheduleScore> find(String code);

    void save(AdaptivePaymentScheduleScore item);

    boolean remove(String code);

    List<AdaptivePaymentScheduleScore> list();
}
