package com.acme.finance.regreport.attestation.target;

public final class AttestationCycles {
    private AttestationCycles() {}

    /** Starts a attestation cycle in status requested. */
    public static AttestationCycle newAttestationCycle(String code, String title) {
        return new AttestationCycle(code, title, "", 0.0, 0, 0.0, 0.0, 0.0, AttestationCycleStatus.REQUESTED);
    }
}
