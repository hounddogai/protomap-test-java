package com.acme.finance.regreport.attestation.quota;

public final class AttestationQuotas {
    private AttestationQuotas() {}

    /** Starts a attestation quota in status planned. */
    public static AttestationQuota newAttestationQuota(String code, String title) {
        return new AttestationQuota(code, title, 0, "", "", "", "", 0.0, 0.0, "", AttestationQuotaStatus.PLANNED);
    }
}
