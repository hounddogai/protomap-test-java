package com.acme.finance.spendctl.vendorspend.variance;

/** One step of the vendor spend reservation calculation. */
public interface VendorSpendReservationModifier {
    String describe();

    double adjust(VendorSpendReservation item, double value);
}
