package com.acme.finance.fpna.planversion.item;

import java.util.List;

/** A rule a manual plan version reservation must pass. Check returns its problems, or none. */
public interface ManualPlanVersionReservationRule {
    List<String> check(ManualPlanVersionReservation item);
}
