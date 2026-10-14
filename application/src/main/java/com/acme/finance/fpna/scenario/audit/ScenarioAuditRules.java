package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioAuditRules {
    private ScenarioAuditRules() {}

    public static ScenarioAuditValidator defaultScenarioAuditValidator() {
        return new ScenarioAuditValidator(
                new ArrayList<>(List.of(
                        new ScenarioAuditBookingDateRangeRule(64, 64),
                        new ScenarioAuditRequiredCodeRule("scenario audit needs an entry"),
                        new ScenarioAuditRequiredTitleRule("scenario audit needs this field"),
                        new ScenarioAuditTitleLengthRule(255))));
    }
}
