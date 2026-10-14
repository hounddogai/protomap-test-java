package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public final class RenewalMilestoneRules {
    private RenewalMilestoneRules() {}

    public static RenewalMilestoneValidator defaultRenewalMilestoneValidator() {
        return new RenewalMilestoneValidator(
                new ArrayList<>(List.of(
                        new RenewalMilestoneEntityCodeLengthRule(86400),
                        new RenewalMilestoneAllowedCodeRule(new ArrayList<>(List.of("weighted", "adaptive"))),
                        new RenewalMilestoneRequiredEntityCodeRule("renewal milestone needs a value"))));
    }
}
