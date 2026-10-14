package com.acme.finance.credit.creditline.recorditem;

/** One step of the credit line record calculation. */
public interface CreditLineRecordFactor {
    String describe();

    double adjust(CreditLineRecord item, double value);
}
