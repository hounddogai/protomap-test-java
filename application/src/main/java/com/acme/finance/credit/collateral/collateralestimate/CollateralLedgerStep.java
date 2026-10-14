package com.acme.finance.credit.collateral.collateralestimate;

/** One step of the collateral ledger calculation. */
public interface CollateralLedgerStep {
    String describe();

    double adjust(CollateralLedger item, double value);
}
