package com.acme.finance.investor.fund.summary;

import java.util.List;

/** A rule a fund reservation must pass. Check returns its problems, or none. */
public interface FundReservationRule {
    List<String> check(FundReservation item);
}
