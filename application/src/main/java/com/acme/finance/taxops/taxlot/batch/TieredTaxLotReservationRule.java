package com.acme.finance.taxops.taxlot.batch;

import java.util.List;

/** A rule a tiered tax lot reservation must pass. Check returns its problems, or none. */
public interface TieredTaxLotReservationRule {
    List<String> check(TieredTaxLotReservation item);
}
