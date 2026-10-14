package com.acme.finance.leasing.paymentschedule.preference;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule preferences by code. */
public interface PaymentSchedulePreferenceStore {
    Optional<PaymentSchedulePreference> find(String code);

    void save(PaymentSchedulePreference item);

    boolean remove(String code);

    List<PaymentSchedulePreference> list();
}
