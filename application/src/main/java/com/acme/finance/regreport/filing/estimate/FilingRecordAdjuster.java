package com.acme.finance.regreport.filing.estimate;

/** One step of the filing record calculation. */
public interface FilingRecordAdjuster {
    String describe();

    double adjust(FilingRecord item, double value);
}
