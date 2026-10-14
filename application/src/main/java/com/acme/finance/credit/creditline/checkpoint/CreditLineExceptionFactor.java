package com.acme.finance.credit.creditline.checkpoint;

/** One step of the credit line exception calculation. */
public interface CreditLineExceptionFactor {
    String describe();

    double adjust(CreditLineException item, double value);
}
