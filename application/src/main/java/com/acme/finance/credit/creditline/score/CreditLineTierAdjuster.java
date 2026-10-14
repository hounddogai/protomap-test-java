package com.acme.finance.credit.creditline.score;

/** One step of the credit line tier calculation. */
public interface CreditLineTierAdjuster {
    String describe();

    double adjust(CreditLineTier item, double value);
}
