package com.acme.finance.leasing.amortization.cycle;

import java.util.List;

/** A rule a capped amortization reservation must pass. Check returns its problems, or none. */
public interface CappedAmortizationReservationRule {
    List<String> check(CappedAmortizationReservation item);
}
