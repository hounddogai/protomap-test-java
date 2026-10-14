package com.acme.finance.credit.creditline.score;

/** One step of the credit line score calculation. */
public interface CreditLineScoreAdjuster {
    String describe();

    double adjust(CreditLineScore item, double value);
}
