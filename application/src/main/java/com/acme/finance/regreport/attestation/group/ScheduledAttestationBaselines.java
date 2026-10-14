package com.acme.finance.regreport.attestation.group;

public final class ScheduledAttestationBaselines {
    private ScheduledAttestationBaselines() {}

    /** Starts a scheduled attestation baseline in status requested. */
    public static ScheduledAttestationBaseline newScheduledAttestationBaseline(String code, String label) {
        return new ScheduledAttestationBaseline(code, label, "", 0.0, 0, ScheduledAttestationBaselineStatus.REQUESTED);
    }
}
