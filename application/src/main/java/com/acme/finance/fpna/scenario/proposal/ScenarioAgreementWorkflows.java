package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioAgreementWorkflows {
    private ScenarioAgreementWorkflows() {}

    public static ScenarioAgreementWorkflow newScenarioAgreementWorkflow(ScenarioAgreementStore store, Clock clock) {
        return new ScenarioAgreementWorkflow(
                store,
                ScenarioAgreementRules.defaultScenarioAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
