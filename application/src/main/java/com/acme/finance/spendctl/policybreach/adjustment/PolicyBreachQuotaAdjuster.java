package com.acme.finance.spendctl.policybreach.adjustment;

/** One step of the policy breach quota calculation. */
public interface PolicyBreachQuotaAdjuster {
    String describe();

    double adjust(PolicyBreachQuota item, double value);
}
