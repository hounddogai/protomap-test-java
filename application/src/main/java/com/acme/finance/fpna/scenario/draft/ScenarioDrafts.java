package com.acme.finance.fpna.scenario.draft;

public final class ScenarioDrafts {
    private ScenarioDrafts() {}

    /** Starts a scenario draft in status planned. */
    public static ScenarioDraft newScenarioDraft(String code, String label) {
        return new ScenarioDraft(code, label, 0, "", false, 0, "", "", "", "", 0, ScenarioDraftStatus.PLANNED);
    }
}
