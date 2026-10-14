package com.acme.finance.fpna.scenario.scenariotemplate;

public final class ScheduledScenarioTemplates {
    private ScheduledScenarioTemplates() {}

    /** Starts a scheduled scenario template in status planned. */
    public static ScheduledScenarioTemplate newScheduledScenarioTemplate(String code, String name) {
        return new ScheduledScenarioTemplate(
                code,
                name,
                0.0,
                0.0,
                0,
                "",
                false,
                0,
                0,
                "",
                0.0,
                ScheduledScenarioTemplateStatus.PLANNED);
    }
}
