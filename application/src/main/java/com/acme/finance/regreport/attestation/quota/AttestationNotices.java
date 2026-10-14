package com.acme.finance.regreport.attestation.quota;

public final class AttestationNotices {
    private AttestationNotices() {}

    /** Starts a attestation notice in status proposed. */
    public static AttestationNotice newAttestationNotice(String code, String name) {
        return new AttestationNotice(code, name, "", 0.0, "", "", AttestationNoticeStatus.PROPOSED);
    }
}
