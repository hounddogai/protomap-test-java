package com.acme.finance.credit.creditline.recorditem;

/** One step of the credit line summary calculation. */
public interface CreditLineSummaryModifier {
    String describe();

    double adjust(CreditLineSummary item, double value);
}
