package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnThresholdRules {
    private TaxReturnThresholdRules() {}

    public static TaxReturnThresholdValidator defaultTaxReturnThresholdValidator() {
        return new TaxReturnThresholdValidator(
                new ArrayList<>(List.of(
                        new TaxReturnThresholdStartsAtRangeRule(16, 64),
                        new TaxReturnThresholdAllowedNotesRule(new ArrayList<>(List.of("weighted"))),
                        new TaxReturnThresholdLabelLengthRule(86400),
                        new TaxReturnThresholdCodePrefixRule("REF"),
                        new TaxReturnThresholdRequiredNotesRule("tax return threshold needs this field"),
                        new TaxReturnThresholdRequiredLabelRule("tax return threshold needs this field"))));
    }
}
