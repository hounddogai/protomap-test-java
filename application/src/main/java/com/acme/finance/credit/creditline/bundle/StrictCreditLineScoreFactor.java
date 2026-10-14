package com.acme.finance.credit.creditline.bundle;

/** One step of the strict credit line score calculation. */
public interface StrictCreditLineScoreFactor {
    String describe();

    double adjust(StrictCreditLineScore item, double value);
}
