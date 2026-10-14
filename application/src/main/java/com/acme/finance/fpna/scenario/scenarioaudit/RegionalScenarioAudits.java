package com.acme.finance.fpna.scenario.scenarioaudit;

public final class RegionalScenarioAudits {
    private RegionalScenarioAudits() {}

    /** Starts a regional scenario audit in status idle. */
    public static RegionalScenarioAudit newRegionalScenarioAudit(String code, String name) {
        return new RegionalScenarioAudit(code, name, "", "", false, "", "", "", 0.0, RegionalScenarioAuditStatus.IDLE);
    }
}
