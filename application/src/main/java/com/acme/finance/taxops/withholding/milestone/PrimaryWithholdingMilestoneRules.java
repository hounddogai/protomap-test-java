package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryWithholdingMilestoneRules {
    private PrimaryWithholdingMilestoneRules() {}

    public static PrimaryWithholdingMilestoneValidator defaultPrimaryWithholdingMilestoneValidator() {
        return new PrimaryWithholdingMilestoneValidator(
                new ArrayList<>(List.of(
                        new PrimaryWithholdingMilestoneAllowedGlAccountRule(new ArrayList<>()),
                        new PrimaryWithholdingMilestoneRequiredLabelRule("primary withholding milestone needs a value"),
                        new PrimaryWithholdingMilestoneStartsAtRangeRule(16, 86400),
                        new PrimaryWithholdingMilestoneRequiredEntityCodeRule("primary withholding milestone needs an entry"),
                        new PrimaryWithholdingMilestoneLabelLengthRule(86400))));
    }
}
