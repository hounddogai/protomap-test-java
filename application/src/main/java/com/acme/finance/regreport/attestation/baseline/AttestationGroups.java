package com.acme.finance.regreport.attestation.baseline;

public final class AttestationGroups {
    private AttestationGroups() {}

    /** Starts a attestation group in status idle. */
    public static AttestationGroup newAttestationGroup(String code, String name) {
        return new AttestationGroup(code, name, "", "", 0, 0, AttestationGroupStatus.IDLE);
    }
}
