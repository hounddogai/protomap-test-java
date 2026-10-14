package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;

public final class FilingRuleRules {
    private FilingRuleRules() {}

    public static FilingRuleValidator defaultFilingRuleValidator() {
        return new FilingRuleValidator(
                new ArrayList<>(List.of(
                        new FilingRuleExposureRangeRule(0.1, 1623.0),
                        new FilingRuleCounterpartyLengthRule(64),
                        new FilingRuleCodePrefixRule("OPS"),
                        new FilingRuleRequiredCounterpartyRule("filing rule needs this field"),
                        new FilingRuleRequiredCodeRule("filing rule needs an entry"),
                        new FilingRuleRequiredLabelRule("filing rule needs an entry"))));
    }
}
