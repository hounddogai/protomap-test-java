package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnMilestoneRules {
    private StatutoryReturnMilestoneRules() {}

    public static StatutoryReturnMilestoneValidator defaultStatutoryReturnMilestoneValidator() {
        return new StatutoryReturnMilestoneValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnMilestoneBatchSizeRangeRule(1000, 1000),
                        new StatutoryReturnMilestoneRequiredNameRule("statutory return milestone needs this field"),
                        new StatutoryReturnMilestoneCodeLengthRule(80),
                        new StatutoryReturnMilestoneCodePrefixRule("Q"),
                        new StatutoryReturnMilestoneAllowedCodeRule(new ArrayList<>(List.of("primary", "scheduled"))))));
    }
}
