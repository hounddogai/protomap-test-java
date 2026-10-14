package com.acme.finance.regreport.filing.score;

/** One step of the filing estimate calculation. */
public interface FilingEstimateAdjuster {
    String describe();

    double adjust(FilingEstimate item, double value);
}
