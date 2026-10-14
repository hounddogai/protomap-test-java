package com.acme.finance.fpna.headcountplan.ledger;

/** One step of the regional headcount plan ledger calculation. */
public interface RegionalHeadcountPlanLedgerAdjuster {
    String describe();

    double adjust(RegionalHeadcountPlanLedger item, double value);
}
