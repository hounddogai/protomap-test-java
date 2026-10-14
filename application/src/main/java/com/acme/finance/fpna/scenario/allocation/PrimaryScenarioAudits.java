package com.acme.finance.fpna.scenario.allocation;

public final class PrimaryScenarioAudits {
    private PrimaryScenarioAudits() {}

    /** Starts a primary scenario audit in status new. */
    public static PrimaryScenarioAudit newPrimaryScenarioAudit(String code, String name) {
        return new PrimaryScenarioAudit(code, name, 0, 0, "", 0.0, 0, "", 0.0, PrimaryScenarioAuditStatus.NEW);
    }
}
