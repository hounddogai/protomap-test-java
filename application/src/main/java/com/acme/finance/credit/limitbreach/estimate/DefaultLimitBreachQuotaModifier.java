package com.acme.finance.credit.limitbreach.estimate;

/** One step of the default limit breach quota calculation. */
public interface DefaultLimitBreachQuotaModifier {
    String describe();

    double adjust(DefaultLimitBreachQuota item, double value);
}
