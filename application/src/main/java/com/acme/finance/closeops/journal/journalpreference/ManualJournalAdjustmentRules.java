package com.acme.finance.closeops.journal.journalpreference;

import java.util.ArrayList;
import java.util.List;

public final class ManualJournalAdjustmentRules {
    private ManualJournalAdjustmentRules() {}

    public static ManualJournalAdjustmentValidator defaultManualJournalAdjustmentValidator() {
        return new ManualJournalAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ManualJournalAdjustmentCodeLengthRule(80),
                        new ManualJournalAdjustmentCodePrefixRule("OPS"),
                        new ManualJournalAdjustmentAllowedNameRule(new ArrayList<>(List.of("default", "batched", "seasonal"))),
                        new ManualJournalAdjustmentQuantityRangeRule(120, 1000))));
    }
}
