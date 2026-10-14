package com.acme.finance.fpna.planversion.variance;

/** One step of the plan version ledger calculation. */
public interface PlanVersionLedgerFactor {
    String describe();

    double adjust(PlanVersionLedger item, double value);
}
