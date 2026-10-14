package com.acme.finance.regreport.attestation.milestone;

public final class AttestationMilestones {
    private AttestationMilestones() {}

    /** Starts a attestation milestone in status proposed. */
    public static AttestationMilestone newAttestationMilestone(String code, String name) {
        return new AttestationMilestone(
                code,
                name,
                0,
                "",
                0.0,
                "",
                0.0,
                "",
                0.0,
                0.0,
                AttestationMilestoneStatus.PROPOSED);
    }
}
