package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ManualNexusRecordRules {
    private ManualNexusRecordRules() {}

    public static ManualNexusRecordValidator defaultManualNexusRecordValidator() {
        return new ManualNexusRecordValidator(
                new ArrayList<>(List.of(
                        new ManualNexusRecordRegionLengthRule(3600),
                        new ManualNexusRecordTagsLimitRule(255, new ArrayList<>(List.of("weighted", "primary", "fallback"))),
                        new ManualNexusRecordCodePrefixRule("X"),
                        new ManualNexusRecordRequiredFiscalPeriodRule("manual nexus record needs a value"))));
    }
}
