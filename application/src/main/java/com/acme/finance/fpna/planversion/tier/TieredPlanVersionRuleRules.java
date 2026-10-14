package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public final class TieredPlanVersionRuleRules {
    private TieredPlanVersionRuleRules() {}

    public static TieredPlanVersionRuleValidator defaultTieredPlanVersionRuleValidator() {
        return new TieredPlanVersionRuleValidator(
                new ArrayList<>(List.of(
                        new TieredPlanVersionRuleCodePrefixRule("Q"),
                        new TieredPlanVersionRuleAllowedNameRule(new ArrayList<>(List.of("capped"))),
                        new TieredPlanVersionRuleLabelLengthRule(3600),
                        new TieredPlanVersionRuleRequiredUnitRule("tiered plan version rule needs an entry"),
                        new TieredPlanVersionRuleArchivedGuardRule(255),
                        new TieredPlanVersionRuleBatchSizeRangeRule(64, 255))));
    }
}
