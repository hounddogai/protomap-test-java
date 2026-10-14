package com.acme.finance.fpna.headcountplan.defaultplanledger;

/** One step of the legacy headcount plan ledger calculation. */
public interface LegacyHeadcountPlanLedgerStep {
    String describe();

    double adjust(LegacyHeadcountPlanLedger item, double value);
}
