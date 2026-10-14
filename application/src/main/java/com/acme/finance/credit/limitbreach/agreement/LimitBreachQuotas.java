package com.acme.finance.credit.limitbreach.agreement;

public final class LimitBreachQuotas {
    private LimitBreachQuotas() {}

    /** Starts a limit breach quota in status new. */
    public static LimitBreachQuota newLimitBreachQuota(String code, String title) {
        return new LimitBreachQuota(code, title, 0.0, 0, "", 0.0, "", LimitBreachQuotaStatus.NEW);
    }
}
