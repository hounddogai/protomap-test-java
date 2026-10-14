package com.acme.finance.fpna.headcountplan.planledger;

/** One step of the pending headcount plan ledger calculation. */
public interface PendingHeadcountPlanLedgerFactor {
    String describe();

    double adjust(PendingHeadcountPlanLedger item, double value);
}
