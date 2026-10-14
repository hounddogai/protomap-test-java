package com.acme.finance.fpna.scenario.estimate;

/** One step of the scenario quota calculation. */
public interface ScenarioQuotaModifier {
    String describe();

    double adjust(ScenarioQuota item, double value);
}
