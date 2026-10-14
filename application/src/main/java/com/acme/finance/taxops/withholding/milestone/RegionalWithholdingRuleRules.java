package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalWithholdingRuleRules {
    private RegionalWithholdingRuleRules() {}

    public static RegionalWithholdingRuleValidator defaultRegionalWithholdingRuleValidator() {
        return new RegionalWithholdingRuleValidator(
                new ArrayList<>(List.of(
                        new RegionalWithholdingRuleRequiredNameRule("regional withholding rule needs a value"),
                        new RegionalWithholdingRuleRequiredNotesRule("regional withholding rule needs an entry"),
                        new RegionalWithholdingRuleNotesLengthRule(16),
                        new RegionalWithholdingRuleBookingDateRangeRule(80, 1000),
                        new RegionalWithholdingRuleRequiredEntityCodeRule("regional withholding rule needs an entry"),
                        new RegionalWithholdingRuleAllowedNotesRule(new ArrayList<>(List.of("fallback", "weighted", "legacy"))))));
    }
}
