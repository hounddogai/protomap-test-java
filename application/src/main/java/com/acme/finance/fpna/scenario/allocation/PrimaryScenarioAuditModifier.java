package com.acme.finance.fpna.scenario.allocation;

/** One step of the primary scenario audit calculation. */
public interface PrimaryScenarioAuditModifier {
    String describe();

    double adjust(PrimaryScenarioAudit item, double value);
}
