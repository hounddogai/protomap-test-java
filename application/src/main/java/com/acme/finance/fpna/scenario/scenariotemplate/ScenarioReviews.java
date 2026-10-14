package com.acme.finance.fpna.scenario.scenariotemplate;

public final class ScenarioReviews {
    private ScenarioReviews() {}

    /** Starts a scenario review in status proposed. */
    public static ScenarioReview newScenarioReview(String code, String name) {
        return new ScenarioReview(code, name, 0, 0, 0.0, 0.0, 0.0, "", false, "", ScenarioReviewStatus.PROPOSED);
    }
}
