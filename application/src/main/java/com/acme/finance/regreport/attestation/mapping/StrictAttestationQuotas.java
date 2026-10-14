package com.acme.finance.regreport.attestation.mapping;

public final class StrictAttestationQuotas {
    private StrictAttestationQuotas() {}

    /** Starts a strict attestation quota in status planned. */
    public static StrictAttestationQuota newStrictAttestationQuota(String code, String title) {
        return new StrictAttestationQuota(code, title, 0, "", "", 0.0, StrictAttestationQuotaStatus.PLANNED);
    }
}
