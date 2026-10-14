package com.acme.finance.taxops.withholding.ledger;

/** One step of the seasonal withholding snapshot calculation. */
public interface SeasonalWithholdingSnapshotStep {
    String describe();

    double adjust(SeasonalWithholdingSnapshot item, double value);
}
