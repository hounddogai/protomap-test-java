package com.acme.finance.leasing.amortization.group;

public final class AmortizationQuotas {
    private AmortizationQuotas() {}

    /** Starts a amortization quota in status proposed. */
    public static AmortizationQuota newAmortizationQuota(String code, String label) {
        return new AmortizationQuota(code, label, 0, 0, "", "", "", 0, 0, 0.0, 0.0, AmortizationQuotaStatus.PROPOSED);
    }
}
