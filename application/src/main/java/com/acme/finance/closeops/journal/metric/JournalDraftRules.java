package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public final class JournalDraftRules {
    private JournalDraftRules() {}

    public static JournalDraftValidator defaultJournalDraftValidator() {
        return new JournalDraftValidator(
                new ArrayList<>(List.of(
                        new JournalDraftRequiredCodeRule("journal draft needs a value"),
                        new JournalDraftFloorValueRangeRule(1.6, 593.3),
                        new JournalDraftEndsAtRangeRule(255, 255),
                        new JournalDraftCodeLengthRule(86400),
                        new JournalDraftLabelLengthRule(64),
                        new JournalDraftAllowedLabelRule(new ArrayList<>(List.of("seasonal", "global", "weighted"))))));
    }
}
