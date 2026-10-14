package com.acme.finance.regreport.attestation.schedule;

public final class AttestationSchedules {
    private AttestationSchedules() {}

    /** Starts a attestation schedule in status new. */
    public static AttestationSchedule newAttestationSchedule(String code, String label) {
        return new AttestationSchedule(code, label, 0, 0, false, 0.0, 0, AttestationScheduleStatus.NEW);
    }
}
