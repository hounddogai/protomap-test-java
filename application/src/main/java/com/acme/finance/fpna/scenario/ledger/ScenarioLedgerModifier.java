package com.acme.finance.fpna.scenario.ledger;

/** One step of the scenario ledger calculation. */
public interface ScenarioLedgerModifier {
    String describe();

    double adjust(ScenarioLedger item, double value);
}
