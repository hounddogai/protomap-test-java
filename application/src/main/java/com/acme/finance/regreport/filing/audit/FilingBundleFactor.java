package com.acme.finance.regreport.filing.audit;

/** One step of the filing bundle calculation. */
public interface FilingBundleFactor {
    String describe();

    double adjust(FilingBundle item, double value);
}
