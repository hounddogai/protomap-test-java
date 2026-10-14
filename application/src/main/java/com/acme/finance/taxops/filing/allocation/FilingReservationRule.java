package com.acme.finance.taxops.filing.allocation;

import java.util.List;

/** A rule a filing reservation must pass. Check returns its problems, or none. */
public interface FilingReservationRule {
    List<String> check(FilingReservation item);
}
