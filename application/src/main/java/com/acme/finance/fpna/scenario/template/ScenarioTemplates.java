package com.acme.finance.fpna.scenario.template;

public final class ScenarioTemplates {
    private ScenarioTemplates() {}

    /** Starts a scenario template in status planned. */
    public static ScenarioTemplate newScenarioTemplate(String code, String title) {
        return new ScenarioTemplate(code, title, "", "", 0.0, "", "", "", ScenarioTemplateStatus.PLANNED);
    }
}
