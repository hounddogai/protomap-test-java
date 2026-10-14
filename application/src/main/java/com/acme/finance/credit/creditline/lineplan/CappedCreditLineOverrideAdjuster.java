package com.acme.finance.credit.creditline.lineplan;

/** One step of the capped credit line override calculation. */
public interface CappedCreditLineOverrideAdjuster {
    String describe();

    double adjust(CappedCreditLineOverride item, double value);
}
