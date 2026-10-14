package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioAgreementRules {
    private ScenarioAgreementRules() {}

    public static ScenarioAgreementValidator defaultScenarioAgreementValidator() {
        return new ScenarioAgreementValidator(
                new ArrayList<>(List.of(
                        new ScenarioAgreementDiscountRangeRule(1.5, 4247.7),
                        new ScenarioAgreementRequiredSegmentRule("scenario agreement needs this field"),
                        new ScenarioAgreementMinimumRangeRule(1.4, 107.0),
                        new ScenarioAgreementCodeLengthRule(86400),
                        new ScenarioAgreementRequiredDescriptionRule("scenario agreement needs a value"))));
    }
}
