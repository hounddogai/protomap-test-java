package com.acme.finance.regreport.attestation.attestationclaim;

public final class RegionalAttestationNotices {
    private RegionalAttestationNotices() {}

    /** Starts a regional attestation notice in status proposed. */
    public static RegionalAttestationNotice newRegionalAttestationNotice(String code, String title) {
        return new RegionalAttestationNotice(code, title, 0.0, "", 0, 0.0, RegionalAttestationNoticeStatus.PROPOSED);
    }
}
