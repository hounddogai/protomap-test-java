package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.List;

public final class RegionalScenarioAuditRules {
    private RegionalScenarioAuditRules() {}

    public static RegionalScenarioAuditValidator defaultRegionalScenarioAuditValidator() {
        return new RegionalScenarioAuditValidator(
                new ArrayList<>(List.of(
                        new RegionalScenarioAuditNameLengthRule(80),
                        new RegionalScenarioAuditRequiredNameRule("regional scenario audit needs this field"),
                        new RegionalScenarioAuditCodePrefixRule("REF"),
                        new RegionalScenarioAuditPinnedGuardRule(0.5))));
    }
}
