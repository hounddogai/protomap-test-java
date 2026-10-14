package com.acme.finance.spendctl.purchasecard.policy;

/** One step of the global purchase card metric calculation. */
public interface GlobalPurchaseCardMetricFactor {
    String describe();

    double adjust(GlobalPurchaseCardMetric item, double value);
}
