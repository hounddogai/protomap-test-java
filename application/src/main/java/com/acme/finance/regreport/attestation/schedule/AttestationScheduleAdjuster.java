package com.acme.finance.regreport.attestation.schedule;

/** One step of the attestation schedule calculation. */
public interface AttestationScheduleAdjuster {
    String describe();

    double adjust(AttestationSchedule item, double value);
}
