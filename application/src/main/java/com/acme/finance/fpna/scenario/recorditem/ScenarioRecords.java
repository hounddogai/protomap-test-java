package com.acme.finance.fpna.scenario.recorditem;

public final class ScenarioRecords {
    private ScenarioRecords() {}

    /** Starts a scenario record in status new. */
    public static ScenarioRecord newScenarioRecord(String code, String name) {
        return new ScenarioRecord(code, name, 0.0, "", 0, "", "", 0.0, false, 0, 0.0, ScenarioRecordStatus.NEW);
    }
}
