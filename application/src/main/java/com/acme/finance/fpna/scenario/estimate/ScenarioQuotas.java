package com.acme.finance.fpna.scenario.estimate;

public final class ScenarioQuotas {
    private ScenarioQuotas() {}

    /** Starts a scenario quota in status idle. */
    public static ScenarioQuota newScenarioQuota(String code, String name) {
        return new ScenarioQuota(code, name, 0, 0, "", 0.0, false, "", "", "", ScenarioQuotaStatus.IDLE);
    }
}
