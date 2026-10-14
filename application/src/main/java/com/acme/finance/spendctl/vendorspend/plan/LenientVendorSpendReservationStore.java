package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;
import java.util.Optional;

/** Keeps lenient vendor spend reservations by code. */
public interface LenientVendorSpendReservationStore {
    Optional<LenientVendorSpendReservation> find(String code);

    void save(LenientVendorSpendReservation item);

    boolean remove(String code);

    List<LenientVendorSpendReservation> list();
}
