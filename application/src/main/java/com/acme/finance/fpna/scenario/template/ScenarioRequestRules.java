package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioRequestRules {
    private ScenarioRequestRules() {}

    public static ScenarioRequestValidator defaultScenarioRequestValidator() {
        return new ScenarioRequestValidator(
                new ArrayList<>(List.of(
                        new ScenarioRequestCodePrefixRule("X"),
                        new ScenarioRequestCurrencyLengthRule(3600),
                        new ScenarioRequestRequiredCountryRule("scenario request needs an entry"),
                        new ScenarioRequestCodeLengthRule(80),
                        new ScenarioRequestBookingDateRangeRule(255, 1000))));
    }
}
