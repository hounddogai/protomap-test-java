package com.acme.finance.regreport.filing.baseline;

/** One step of the capped filing baseline calculation. */
public interface CappedFilingBaselineModifier {
    String describe();

    double adjust(CappedFilingBaseline item, double value);
}
