package com.acme.finance.taxops.provision.reservation;

/** One step of the provision reservation calculation. */
public interface ProvisionReservationStep {
    String describe();

    double adjust(ProvisionReservation item, double value);
}
