package com.acme.finance.regreport.attestation.quota;

/** One step of the attestation reservation calculation. */
public interface AttestationReservationStep {
    String describe();

    double adjust(AttestationReservation item, double value);
}
