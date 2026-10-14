package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalWithholdingMilestoneRules {
    private SeasonalWithholdingMilestoneRules() {}

    public static SeasonalWithholdingMilestoneValidator defaultSeasonalWithholdingMilestoneValidator() {
        return new SeasonalWithholdingMilestoneValidator(
                new ArrayList<>(List.of(
                        new SeasonalWithholdingMilestoneCodeLengthRule(80),
                        new SeasonalWithholdingMilestoneAllowedCodeRule(new ArrayList<>()),
                        new SeasonalWithholdingMilestoneCodePrefixRule("REF"),
                        new SeasonalWithholdingMilestoneRequiredTitleRule("seasonal withholding milestone needs this field"))));
    }
}
