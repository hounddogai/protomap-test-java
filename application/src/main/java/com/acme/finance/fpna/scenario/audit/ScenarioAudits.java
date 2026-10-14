package com.acme.finance.fpna.scenario.audit;

public final class ScenarioAudits {
    private ScenarioAudits() {}

    /** Starts a scenario audit in status draft. */
    public static ScenarioAudit newScenarioAudit(String code, String title) {
        return new ScenarioAudit(code, title, 0.0, "", 0, 0, ScenarioAuditStatus.DRAFT);
    }
}
