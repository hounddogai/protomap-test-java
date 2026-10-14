package com.acme.finance.credit.limitbreach.estimate;

public final class DefaultLimitBreachQuotas {
    private DefaultLimitBreachQuotas() {}

    /** Starts a default limit breach quota in status planned. */
    public static DefaultLimitBreachQuota newDefaultLimitBreachQuota(String code, String title) {
        return new DefaultLimitBreachQuota(
                code,
                title,
                0.0,
                0.0,
                0,
                0.0,
                0,
                0,
                "",
                DefaultLimitBreachQuotaStatus.PLANNED);
    }
}
