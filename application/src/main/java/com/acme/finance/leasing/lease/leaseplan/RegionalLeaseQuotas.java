package com.acme.finance.leasing.lease.leaseplan;

public final class RegionalLeaseQuotas {
    private RegionalLeaseQuotas() {}

    /** Starts a regional lease quota in status planned. */
    public static RegionalLeaseQuota newRegionalLeaseQuota(String code, String label) {
        return new RegionalLeaseQuota(code, label, "", 0, "", false, 0, "", 0, RegionalLeaseQuotaStatus.PLANNED);
    }
}
