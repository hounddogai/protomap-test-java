package com.acme.finance.regreport.attestation.schedule;

public final class AttestationLedgers {
    private AttestationLedgers() {}

    /** Starts a attestation ledger in status open. */
    public static AttestationLedger newAttestationLedger(String code, String name) {
        return new AttestationLedger(code, name, 0, false, "", 0.0, "", "", 0.0, AttestationLedgerStatus.OPEN);
    }
}
