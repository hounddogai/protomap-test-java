package com.acme.finance.spendctl.policybreach.rollup;

public final class RegionalPolicyBreachQuotas {
    private RegionalPolicyBreachQuotas() {}

    /** Starts a regional policy breach quota in status created. */
    public static RegionalPolicyBreachQuota newRegionalPolicyBreachQuota(String code, String title) {
        return new RegionalPolicyBreachQuota(code, title, "", "", "", "", 0.0, RegionalPolicyBreachQuotaStatus.CREATED);
    }
}
