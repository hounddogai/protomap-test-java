package com.acme.finance.taxops.filing.request;

/** One step of the filing request calculation. */
public interface FilingRequestFactor {
    String describe();

    double adjust(FilingRequest item, double value);
}
