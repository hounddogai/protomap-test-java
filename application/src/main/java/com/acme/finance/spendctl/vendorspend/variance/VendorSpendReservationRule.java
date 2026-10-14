package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;

/** A rule a vendor spend reservation must pass. Check returns its problems, or none. */
public interface VendorSpendReservationRule {
    List<String> check(VendorSpendReservation item);
}
