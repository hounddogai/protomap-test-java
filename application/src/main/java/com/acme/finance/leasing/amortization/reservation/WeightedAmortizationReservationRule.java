package com.acme.finance.leasing.amortization.reservation;

import java.util.List;

/** A rule a weighted amortization reservation must pass. Check returns its problems, or none. */
public interface WeightedAmortizationReservationRule {
    List<String> check(WeightedAmortizationReservation item);
}
