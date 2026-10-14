package com.acme.finance.fpna.planversion.reservation;

import java.util.List;

/** A rule a plan version reservation must pass. Check returns its problems, or none. */
public interface PlanVersionReservationRule {
    List<String> check(PlanVersionReservation item);
}
