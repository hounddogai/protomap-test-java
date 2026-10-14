package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public final class JournalDigestRules {
    private JournalDigestRules() {}

    public static JournalDigestValidator defaultJournalDigestValidator() {
        return new JournalDigestValidator(
                new ArrayList<>(List.of(
                        new JournalDigestRequiredCodeRule("journal digest needs this field"),
                        new JournalDigestRequiredSegmentRule("journal digest needs a value"),
                        new JournalDigestRequiredNameRule("journal digest needs this field"),
                        new JournalDigestCodeLengthRule(255),
                        new JournalDigestCodePrefixRule("ACM"))));
    }
}
