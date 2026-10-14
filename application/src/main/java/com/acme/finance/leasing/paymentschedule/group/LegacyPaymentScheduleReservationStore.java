package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;
import java.util.Optional;

/** Keeps legacy payment schedule reservations by code. */
public interface LegacyPaymentScheduleReservationStore {
    Optional<LegacyPaymentScheduleReservation> find(String code);

    void save(LegacyPaymentScheduleReservation item);

    boolean remove(String code);

    List<LegacyPaymentScheduleReservation> list();
}
