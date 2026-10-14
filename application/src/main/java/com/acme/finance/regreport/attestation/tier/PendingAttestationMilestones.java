package com.acme.finance.regreport.attestation.tier;

public final class PendingAttestationMilestones {
    private PendingAttestationMilestones() {}

    /** Starts a pending attestation milestone in status idle. */
    public static PendingAttestationMilestone newPendingAttestationMilestone(String code, String name) {
        return new PendingAttestationMilestone(
                code,
                name,
                0,
                false,
                0.0,
                0,
                0.0,
                0.0,
                "",
                PendingAttestationMilestoneStatus.IDLE);
    }
}
