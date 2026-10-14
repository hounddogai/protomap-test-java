package com.acme.finance.taxops.taxlot.profile;

import java.util.List;

/** A rule a tax lot reservation must pass. Check returns its problems, or none. */
public interface TaxLotReservationRule {
    List<String> check(TaxLotReservation item);
}
