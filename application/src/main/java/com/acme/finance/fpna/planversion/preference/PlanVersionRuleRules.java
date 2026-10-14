package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionRuleRules {
    private PlanVersionRuleRules() {}

    public static PlanVersionRuleValidator defaultPlanVersionRuleValidator() {
        return new PlanVersionRuleValidator(
                new ArrayList<>(List.of(
                        new PlanVersionRuleRequiredFiscalPeriodRule("plan version rule needs a value"),
                        new PlanVersionRuleCodeLengthRule(32),
                        new PlanVersionRuleRequiredChecksumRule("plan version rule needs this field"),
                        new PlanVersionRuleApprovalLimitRangeRule(7.6, 2610.1),
                        new PlanVersionRuleRequiredCodeRule("plan version rule needs this field"),
                        new PlanVersionRuleLabelLengthRule(64))));
    }
}
