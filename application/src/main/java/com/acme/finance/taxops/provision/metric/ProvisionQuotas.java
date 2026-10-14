package com.acme.finance.taxops.provision.metric;

public final class ProvisionQuotas {
    private ProvisionQuotas() {}

    /** Starts a provision quota in status planned. */
    public static ProvisionQuota newProvisionQuota(String code, String label) {
        return new ProvisionQuota(code, label, "", 0.0, "", 0.0, 0, 0.0, false, ProvisionQuotaStatus.PLANNED);
    }
}
