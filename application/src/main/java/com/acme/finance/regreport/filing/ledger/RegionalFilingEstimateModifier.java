package com.acme.finance.regreport.filing.ledger;

/** One step of the regional filing estimate calculation. */
public interface RegionalFilingEstimateModifier {
    String describe();

    double adjust(RegionalFilingEstimate item, double value);
}
