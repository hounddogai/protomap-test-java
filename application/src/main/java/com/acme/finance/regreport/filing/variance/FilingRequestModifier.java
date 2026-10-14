package com.acme.finance.regreport.filing.variance;

/** One step of the filing request calculation. */
public interface FilingRequestModifier {
    String describe();

    double adjust(FilingRequest item, double value);
}
