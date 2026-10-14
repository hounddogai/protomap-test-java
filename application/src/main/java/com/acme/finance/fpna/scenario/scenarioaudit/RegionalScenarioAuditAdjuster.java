package com.acme.finance.fpna.scenario.scenarioaudit;

/** One step of the regional scenario audit calculation. */
public interface RegionalScenarioAuditAdjuster {
    String describe();

    double adjust(RegionalScenarioAudit item, double value);
}
