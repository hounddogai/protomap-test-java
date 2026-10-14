package com.acme.finance.leasing.amortization.cycle;

import java.util.List;

/** A rule a amortization reservation must pass. Check returns its problems, or none. */
public interface AmortizationReservationRule {
    List<String> check(AmortizationReservation item);
}
