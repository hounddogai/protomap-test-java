package com.acme.finance.regreport.filing.filingcheckpoint;

/** One step of the filing baseline calculation. */
public interface FilingBaselineModifier {
    String describe();

    double adjust(FilingBaseline item, double value);
}
