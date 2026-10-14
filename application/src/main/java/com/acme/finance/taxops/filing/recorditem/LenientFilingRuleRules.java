package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class LenientFilingRuleRules {
    private LenientFilingRuleRules() {}

    public static LenientFilingRuleValidator defaultLenientFilingRuleValidator() {
        return new LenientFilingRuleValidator(
                new ArrayList<>(List.of(
                        new LenientFilingRuleRequiredCodeRule("lenient filing rule needs a value"),
                        new LenientFilingRuleNotesLengthRule(1000),
                        new LenientFilingRuleRateRangeRule(3.2, 3707.2))));
    }
}
