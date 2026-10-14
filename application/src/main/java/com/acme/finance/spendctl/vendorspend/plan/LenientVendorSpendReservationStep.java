package com.acme.finance.spendctl.vendorspend.plan;

/** One step of the lenient vendor spend reservation calculation. */
public interface LenientVendorSpendReservationStep {
    String describe();

    double adjust(LenientVendorSpendReservation item, double value);
}
