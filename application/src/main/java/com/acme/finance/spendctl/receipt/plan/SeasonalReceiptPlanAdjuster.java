package com.acme.finance.spendctl.receipt.plan;

/** One step of the seasonal receipt plan calculation. */
public interface SeasonalReceiptPlanAdjuster {
    String describe();

    double adjust(SeasonalReceiptPlan item, double value);
}
