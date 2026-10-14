package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryScenarioAuditRules {
    private PrimaryScenarioAuditRules() {}

    public static PrimaryScenarioAuditValidator defaultPrimaryScenarioAuditValidator() {
        return new PrimaryScenarioAuditValidator(
                new ArrayList<>(List.of(
                        new PrimaryScenarioAuditRequiredDescriptionRule("primary scenario audit needs an entry"),
                        new PrimaryScenarioAuditReviewerLengthRule(32),
                        new PrimaryScenarioAuditDurationMinutesRangeRule(32, 80),
                        new PrimaryScenarioAuditAllowedReviewerRule(new ArrayList<>(List.of("adaptive", "weighted"))))));
    }
}
