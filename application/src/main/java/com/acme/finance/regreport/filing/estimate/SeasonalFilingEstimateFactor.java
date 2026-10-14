package com.acme.finance.regreport.filing.estimate;

/** One step of the seasonal filing estimate calculation. */
public interface SeasonalFilingEstimateFactor {
    String describe();

    double adjust(SeasonalFilingEstimate item, double value);
}
