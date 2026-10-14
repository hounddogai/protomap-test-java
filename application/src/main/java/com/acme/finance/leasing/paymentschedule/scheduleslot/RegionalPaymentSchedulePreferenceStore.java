package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;
import java.util.Optional;

/** Keeps regional payment schedule preferences by code. */
public interface RegionalPaymentSchedulePreferenceStore {
    Optional<RegionalPaymentSchedulePreference> find(String code);

    void save(RegionalPaymentSchedulePreference item);

    boolean remove(String code);

    List<RegionalPaymentSchedulePreference> list();
}
