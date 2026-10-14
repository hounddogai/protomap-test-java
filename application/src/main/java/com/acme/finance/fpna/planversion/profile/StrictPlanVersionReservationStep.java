package com.acme.finance.fpna.planversion.profile;

/** One step of the strict plan version reservation calculation. */
public interface StrictPlanVersionReservationStep {
    String describe();

    double adjust(StrictPlanVersionReservation item, double value);
}
