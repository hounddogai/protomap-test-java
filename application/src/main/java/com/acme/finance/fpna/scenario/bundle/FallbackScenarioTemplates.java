package com.acme.finance.fpna.scenario.bundle;

public final class FallbackScenarioTemplates {
    private FallbackScenarioTemplates() {}

    /** Starts a fallback scenario template in status new. */
    public static FallbackScenarioTemplate newFallbackScenarioTemplate(String code, String title) {
        return new FallbackScenarioTemplate(
                code,
                title,
                "",
                0,
                0.0,
                0.0,
                0.0,
                0,
                "",
                "",
                "",
                FallbackScenarioTemplateStatus.NEW);
    }
}
