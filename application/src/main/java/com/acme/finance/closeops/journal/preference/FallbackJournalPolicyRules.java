package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public final class FallbackJournalPolicyRules {
    private FallbackJournalPolicyRules() {}

    public static FallbackJournalPolicyValidator defaultFallbackJournalPolicyValidator() {
        return new FallbackJournalPolicyValidator(
                new ArrayList<>(List.of(
                        new FallbackJournalPolicyCodePrefixRule("Q"),
                        new FallbackJournalPolicyUnitLengthRule(64),
                        new FallbackJournalPolicyLabelLengthRule(255),
                        new FallbackJournalPolicyRequiredLabelRule("fallback journal policy needs a value"),
                        new FallbackJournalPolicyRequiredCodeRule("fallback journal policy needs a value"),
                        new FallbackJournalPolicyRequiredUnitRule("fallback journal policy needs an entry"))));
    }
}
