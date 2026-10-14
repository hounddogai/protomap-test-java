package com.acme.finance.credit.rating.cycle;

import java.util.List;

/** A rule a rating reservation must pass. Check returns its problems, or none. */
public interface RatingReservationRule {
    List<String> check(RatingReservation item);
}
