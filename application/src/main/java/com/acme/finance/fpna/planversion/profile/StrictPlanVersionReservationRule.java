package com.acme.finance.fpna.planversion.profile;

import java.util.List;

/** A rule a strict plan version reservation must pass. Check returns its problems, or none. */
public interface StrictPlanVersionReservationRule {
    List<String> check(StrictPlanVersionReservation item);
}
