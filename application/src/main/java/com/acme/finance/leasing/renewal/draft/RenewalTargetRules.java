package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public final class RenewalTargetRules {
    private RenewalTargetRules() {}

    public static RenewalTargetValidator defaultRenewalTargetValidator() {
        return new RenewalTargetValidator(
                new ArrayList<>(List.of(
                        new RenewalTargetRequiredNotesRule("renewal target needs an entry"),
                        new RenewalTargetWeightRangeRule(3.2, 4874.9),
                        new RenewalTargetSummaryLengthRule(120),
                        new RenewalTargetCodeLengthRule(3600))));
    }
}
