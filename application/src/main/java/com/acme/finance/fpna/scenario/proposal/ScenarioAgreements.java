package com.acme.finance.fpna.scenario.proposal;

public final class ScenarioAgreements {
    private ScenarioAgreements() {}

    /** Starts a scenario agreement in status planned. */
    public static ScenarioAgreement newScenarioAgreement(String code, String label) {
        return new ScenarioAgreement(code, label, "", "", "", 0.0, "", 0.0, 0.0, ScenarioAgreementStatus.PLANNED);
    }
}
