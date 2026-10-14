package com.acme.finance.regreport.attestation.quota;

public final class AttestationRecords {
    private AttestationRecords() {}

    /** Starts a attestation record in status proposed. */
    public static AttestationRecord newAttestationRecord(String code, String name) {
        return new AttestationRecord(code, name, 0, 0.0, "", AttestationRecordStatus.PROPOSED);
    }
}
