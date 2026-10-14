package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAmortizationRecordRules {
    private LegacyAmortizationRecordRules() {}

    public static LegacyAmortizationRecordValidator defaultLegacyAmortizationRecordValidator() {
        return new LegacyAmortizationRecordValidator(
                new ArrayList<>(List.of(
                        new LegacyAmortizationRecordPhoneLengthRule(1000),
                        new LegacyAmortizationRecordCodePrefixRule("REF"),
                        new LegacyAmortizationRecordDescriptionLengthRule(120))));
    }
}
