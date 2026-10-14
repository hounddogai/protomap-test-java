package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class WeightedJournalPolicyRules {
    private WeightedJournalPolicyRules() {}

    public static WeightedJournalPolicyValidator defaultWeightedJournalPolicyValidator() {
        return new WeightedJournalPolicyValidator(
                new ArrayList<>(List.of(
                        new WeightedJournalPolicyTitleLengthRule(255),
                        new WeightedJournalPolicyAllowedCodeRule(new ArrayList<>(List.of("pending"))),
                        new WeightedJournalPolicyValueDateRangeRule(80, 86400),
                        new WeightedJournalPolicyRateRangeRule(9.2, 4008.6))));
    }
}
