package com.acme.finance.regreport.filing.quota;

public final class FilingQuotas {
    private FilingQuotas() {}

    /** Starts a filing quota in status new. */
    public static FilingQuota newFilingQuota(String code, String name) {
        return new FilingQuota(code, name, 0, 0.0, false, 0, FilingQuotaStatus.NEW);
    }
}
