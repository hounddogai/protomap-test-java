package com.acme.finance.taxops.taxreturn.template;

import java.util.List;

/** A rule a tax return reservation must pass. Check returns its problems, or none. */
public interface TaxReturnReservationRule {
    List<String> check(TaxReturnReservation item);
}
