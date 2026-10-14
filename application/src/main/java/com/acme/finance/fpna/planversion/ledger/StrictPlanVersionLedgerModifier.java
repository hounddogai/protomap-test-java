package com.acme.finance.fpna.planversion.ledger;

/** One step of the strict plan version ledger calculation. */
public interface StrictPlanVersionLedgerModifier {
    String describe();

    double adjust(StrictPlanVersionLedger item, double value);
}
