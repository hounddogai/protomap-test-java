package com.acme.finance.credit.creditline.plan;

/** One step of the credit line override calculation. */
public interface CreditLineOverrideFactor {
    String describe();

    double adjust(CreditLineOverride item, double value);
}
