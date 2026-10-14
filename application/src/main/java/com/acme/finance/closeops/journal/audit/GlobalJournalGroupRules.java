package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalJournalGroupRules {
    private GlobalJournalGroupRules() {}

    public static GlobalJournalGroupValidator defaultGlobalJournalGroupValidator() {
        return new GlobalJournalGroupValidator(
                new ArrayList<>(List.of(
                        new GlobalJournalGroupCodePrefixRule("REF"),
                        new GlobalJournalGroupMarginRangeRule(7.7, 2556.0),
                        new GlobalJournalGroupAllowedCodeRule(new ArrayList<>()),
                        new GlobalJournalGroupVisibleGuardRule(120),
                        new GlobalJournalGroupCodeLengthRule(80))));
    }
}
