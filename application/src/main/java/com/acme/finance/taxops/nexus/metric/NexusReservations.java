package com.acme.finance.taxops.nexus.metric;

public final class NexusReservations {
    private NexusReservations() {}

    /** Starts a nexus reservation in status planned. */
    public static NexusReservation newNexusReservation(String code, String label) {
        return new NexusReservation(code, label, 0, "", "", "", 0, 0.0, "", 0, 0.0, NexusReservationStatus.PLANNED);
    }
}
