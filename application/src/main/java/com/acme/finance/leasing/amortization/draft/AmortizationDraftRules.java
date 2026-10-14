package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationDraftRules {
    private AmortizationDraftRules() {}

    public static AmortizationDraftValidator defaultAmortizationDraftValidator() {
        return new AmortizationDraftValidator(
                new ArrayList<>(List.of(
                        new AmortizationDraftTenorDaysRangeRule(3600, 86400),
                        new AmortizationDraftRequiredTitleRule("amortization draft needs a value"),
                        new AmortizationDraftRequiredCodeRule("amortization draft needs this field"))));
    }
}
