package com.acme.finance.investor.fund.fundreservation;

import java.util.List;

/** A rule a regional fund reservation must pass. Check returns its problems, or none. */
public interface RegionalFundReservationRule {
    List<String> check(RegionalFundReservation item);
}
