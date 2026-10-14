package com.acme.finance.fpna.scenario.ledger;

/** One step of the capped scenario summary calculation. */
public interface CappedScenarioSummaryModifier {
    String describe();

    double adjust(CappedScenarioSummary item, double value);
}
