package com.acme.finance.credit.creditline.milestone;

/** One step of the credit line milestone calculation. */
public interface CreditLineMilestoneFactor {
    String describe();

    double adjust(CreditLineMilestone item, double value);
}
