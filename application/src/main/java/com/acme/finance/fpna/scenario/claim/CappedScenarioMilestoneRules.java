package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public final class CappedScenarioMilestoneRules {
    private CappedScenarioMilestoneRules() {}

    public static CappedScenarioMilestoneValidator defaultCappedScenarioMilestoneValidator() {
        return new CappedScenarioMilestoneValidator(
                new ArrayList<>(List.of(
                        new CappedScenarioMilestoneAllowedTitleRule(new ArrayList<>(List.of("fallback", "regional", "lenient"))),
                        new CappedScenarioMilestoneCodePrefixRule("OPS"),
                        new CappedScenarioMilestoneCodeLengthRule(120),
                        new CappedScenarioMilestoneExternalRefLengthRule(255),
                        new CappedScenarioMilestoneRequiredExternalRefRule("capped scenario milestone needs this field"),
                        new CappedScenarioMilestoneBatchSizeRangeRule(16, 120))));
    }
}
