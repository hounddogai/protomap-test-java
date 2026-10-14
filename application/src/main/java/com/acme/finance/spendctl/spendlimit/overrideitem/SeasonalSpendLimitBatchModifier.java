package com.acme.finance.spendctl.spendlimit.overrideitem;

/** One step of the seasonal spend limit batch calculation. */
public interface SeasonalSpendLimitBatchModifier {
    String describe();

    double adjust(SeasonalSpendLimitBatch item, double value);
}
