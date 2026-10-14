package com.acme.finance.regreport.filing.filingbaseline;

/** One step of the rolling filing baseline calculation. */
public interface RollingFilingBaselineFactor {
    String describe();

    double adjust(RollingFilingBaseline item, double value);
}
