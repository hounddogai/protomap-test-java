package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public final class LegacyTaxReturnRecordRules {
    private LegacyTaxReturnRecordRules() {}

    public static LegacyTaxReturnRecordValidator defaultLegacyTaxReturnRecordValidator() {
        return new LegacyTaxReturnRecordValidator(
                new ArrayList<>(List.of(
                        new LegacyTaxReturnRecordAttemptsRangeRule(86400, 86400),
                        new LegacyTaxReturnRecordTitleLengthRule(120),
                        new LegacyTaxReturnRecordRequiredRegionRule("legacy tax return record needs an entry"),
                        new LegacyTaxReturnRecordCreatedAtRangeRule(1000, 1000),
                        new LegacyTaxReturnRecordRegionLengthRule(32),
                        new LegacyTaxReturnRecordAllowedCodeRule(new ArrayList<>(List.of("weighted"))))));
    }
}
