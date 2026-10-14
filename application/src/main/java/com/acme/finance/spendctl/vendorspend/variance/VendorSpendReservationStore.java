package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend reservations by code. */
public interface VendorSpendReservationStore {
    Optional<VendorSpendReservation> find(String code);

    void save(VendorSpendReservation item);

    boolean remove(String code);

    List<VendorSpendReservation> list();
}
