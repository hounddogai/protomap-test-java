package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps primary payment schedule rollups by code. */
public interface PrimaryPaymentScheduleRollupStore {
    Optional<PrimaryPaymentScheduleRollup> find(String code);

    void save(PrimaryPaymentScheduleRollup item);

    boolean remove(String code);

    List<PrimaryPaymentScheduleRollup> list();
}
