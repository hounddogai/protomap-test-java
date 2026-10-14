package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public final class LenientJournalThresholdRules {
    private LenientJournalThresholdRules() {}

    public static LenientJournalThresholdValidator defaultLenientJournalThresholdValidator() {
        return new LenientJournalThresholdValidator(
                new ArrayList<>(List.of(
                        new LenientJournalThresholdCodePrefixRule("OPS"),
                        new LenientJournalThresholdAllowedCodeRule(new ArrayList<>(List.of("strict", "weighted"))),
                        new LenientJournalThresholdCodeLengthRule(64),
                        new LenientJournalThresholdUpdatedAtRangeRule(120, 3600),
                        new LenientJournalThresholdRequiredExternalRefRule("lenient journal threshold needs this field"))));
    }
}
