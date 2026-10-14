package com.acme.finance.taxops.filing.cycle;

public final class FilingQuotas {
    private FilingQuotas() {}

    /** Starts a filing quota in status requested. */
    public static FilingQuota newFilingQuota(String code, String title) {
        return new FilingQuota(code, title, 0.0, 0.0, "", 0.0, FilingQuotaStatus.REQUESTED);
    }
}
