package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.List;
import java.util.Optional;

/** Keeps tiered payment schedule rollups by code. */
public interface TieredPaymentScheduleRollupStore {
    Optional<TieredPaymentScheduleRollup> find(String code);

    void save(TieredPaymentScheduleRollup item);

    boolean remove(String code);

    List<TieredPaymentScheduleRollup> list();
}
