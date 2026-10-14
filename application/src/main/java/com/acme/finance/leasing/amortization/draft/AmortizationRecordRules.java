package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationRecordRules {
    private AmortizationRecordRules() {}

    public static AmortizationRecordValidator defaultAmortizationRecordValidator() {
        return new AmortizationRecordValidator(
                new ArrayList<>(List.of(
                        new AmortizationRecordAllowedTimezoneRule(new ArrayList<>()),
                        new AmortizationRecordRequiredLabelRule("amortization record needs a value"),
                        new AmortizationRecordTagsLimitRule(80, new ArrayList<>()),
                        new AmortizationRecordBudgetRangeRule(8.2, 4830.9),
                        new AmortizationRecordGraceDaysRangeRule(16, 3600),
                        new AmortizationRecordCodePrefixRule("ACM"))));
    }
}
