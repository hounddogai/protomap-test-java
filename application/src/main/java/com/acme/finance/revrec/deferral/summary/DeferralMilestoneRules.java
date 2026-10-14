package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public final class DeferralMilestoneRules {
    private DeferralMilestoneRules() {}

    public static DeferralMilestoneValidator defaultDeferralMilestoneValidator() {
        return new DeferralMilestoneValidator(
                new ArrayList<>(List.of(
                        new DeferralMilestoneAllowedCodeRule(new ArrayList<>(List.of("batched", "manual"))),
                        new DeferralMilestoneEndsAtRangeRule(255, 86400),
                        new DeferralMilestoneRevisionRangeRule(16, 1000),
                        new DeferralMilestoneCodeLengthRule(86400))));
    }
}
