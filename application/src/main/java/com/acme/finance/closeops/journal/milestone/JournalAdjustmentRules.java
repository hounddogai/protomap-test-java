package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public final class JournalAdjustmentRules {
    private JournalAdjustmentRules() {}

    public static JournalAdjustmentValidator defaultJournalAdjustmentValidator() {
        return new JournalAdjustmentValidator(
                new ArrayList<>(List.of(
                        new JournalAdjustmentRequiredCountryRule("journal adjustment needs an entry"),
                        new JournalAdjustmentActiveGuardRule(3.4),
                        new JournalAdjustmentRequiredCurrencyRule("journal adjustment needs an entry"),
                        new JournalAdjustmentExposureRangeRule(2.3, 118.4))));
    }
}
