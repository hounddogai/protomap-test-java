package com.acme.finance.spendctl.vendorspend.plan;

import java.util.List;

/** A rule a lenient vendor spend reservation must pass. Check returns its problems, or none. */
public interface LenientVendorSpendReservationRule {
    List<String> check(LenientVendorSpendReservation item);
}
