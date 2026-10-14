package com.acme.finance.taxops.nexus.metric;

/** One step of the nexus reservation calculation. */
public interface NexusReservationModifier {
    String describe();

    double adjust(NexusReservation item, double value);
}
