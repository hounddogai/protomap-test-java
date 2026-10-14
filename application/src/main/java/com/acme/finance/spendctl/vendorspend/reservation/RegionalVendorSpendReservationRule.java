package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;

/** A rule a regional vendor spend reservation must pass. Check returns its problems, or none. */
public interface RegionalVendorSpendReservationRule {
    List<String> check(RegionalVendorSpendReservation item);
}
