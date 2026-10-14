package com.acme.finance.regreport.attestation.group;

public final class StrictAttestationNotices {
    private StrictAttestationNotices() {}

    /** Starts a strict attestation notice in status created. */
    public static StrictAttestationNotice newStrictAttestationNotice(String code, String name) {
        return new StrictAttestationNotice(
                code,
                name,
                0,
                0.0,
                0.0,
                "",
                0,
                false,
                StrictAttestationNoticeStatus.CREATED);
    }
}
