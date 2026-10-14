package com.acme.finance.investor.fund.reservation;

import java.util.List;

/** A rule a weighted fund reservation must pass. Check returns its problems, or none. */
public interface WeightedFundReservationRule {
    List<String> check(WeightedFundReservation item);
}
