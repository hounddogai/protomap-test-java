package com.acme.finance.regreport.attestation.quota;

public final class CappedAttestationNotices {
    private CappedAttestationNotices() {}

    /** Starts a capped attestation notice in status new. */
    public static CappedAttestationNotice newCappedAttestationNotice(String code, String name) {
        return new CappedAttestationNotice(
                code,
                name,
                "",
                "",
                0,
                0.0,
                0,
                "",
                "",
                "",
                "",
                CappedAttestationNoticeStatus.NEW);
    }
}
