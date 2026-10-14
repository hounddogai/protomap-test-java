package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseRecordRules {
    private PeriodCloseRecordRules() {}

    public static PeriodCloseRecordValidator defaultPeriodCloseRecordValidator() {
        return new PeriodCloseRecordValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseRecordRequiredDescriptionRule("period close record needs this field"),
                        new PeriodCloseRecordRequiredNotesRule("period close record needs this field"),
                        new PeriodCloseRecordCodePrefixRule("Q"))));
    }
}
