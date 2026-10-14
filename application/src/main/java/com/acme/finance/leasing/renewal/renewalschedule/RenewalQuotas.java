package com.acme.finance.leasing.renewal.renewalschedule;

public final class RenewalQuotas {
    private RenewalQuotas() {}

    /** Starts a renewal quota in status planned. */
    public static RenewalQuota newRenewalQuota(String code, String title) {
        return new RenewalQuota(code, title, 0, 0.0, 0, "", "", "", false, 0, 0, RenewalQuotaStatus.PLANNED);
    }
}
