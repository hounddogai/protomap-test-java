package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioProposalRules {
    private ScenarioProposalRules() {}

    public static ScenarioProposalValidator defaultScenarioProposalValidator() {
        return new ScenarioProposalValidator(
                new ArrayList<>(List.of(
                        new ScenarioProposalNameLengthRule(86400),
                        new ScenarioProposalRequiredNameRule("scenario proposal needs a value"),
                        new ScenarioProposalRequiredTitleRule("scenario proposal needs an entry"),
                        new ScenarioProposalCodeLengthRule(120))));
    }
}
