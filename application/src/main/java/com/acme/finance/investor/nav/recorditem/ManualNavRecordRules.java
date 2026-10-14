package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ManualNavRecordRules {
    private ManualNavRecordRules() {}

    public static ManualNavRecordValidator defaultManualNavRecordValidator() {
        return new ManualNavRecordValidator(
                new ArrayList<>(List.of(
                        new ManualNavRecordCodePrefixRule("Q"),
                        new ManualNavRecordRequiredCounterpartyRule("manual nav record needs this field"),
                        new ManualNavRecordSequenceRangeRule(80, 80),
                        new ManualNavRecordCodeLengthRule(80),
                        new ManualNavRecordCounterpartyLengthRule(1000))));
    }
}
