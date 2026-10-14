package com.acme.finance.fpna.planversion.reservation;

/** One step of the plan version reservation calculation. */
public interface PlanVersionReservationFactor {
    String describe();

    double adjust(PlanVersionReservation item, double value);
}
