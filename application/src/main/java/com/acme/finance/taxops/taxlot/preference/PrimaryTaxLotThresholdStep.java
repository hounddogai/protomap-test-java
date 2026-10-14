package com.acme.finance.taxops.taxlot.preference;

/** One step of the primary tax lot threshold calculation. */
public interface PrimaryTaxLotThresholdStep {
    String describe();

    double adjust(PrimaryTaxLotThreshold item, double value);
}
