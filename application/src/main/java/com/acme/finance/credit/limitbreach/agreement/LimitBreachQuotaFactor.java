package com.acme.finance.credit.limitbreach.agreement;

/** One step of the limit breach quota calculation. */
public interface LimitBreachQuotaFactor {
    String describe();

    double adjust(LimitBreachQuota item, double value);
}
