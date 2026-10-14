package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationBatchRules {
    private AmortizationBatchRules() {}

    public static AmortizationBatchValidator defaultAmortizationBatchValidator() {
        return new AmortizationBatchValidator(
                new ArrayList<>(List.of(
                        new AmortizationBatchCodeLengthRule(1000),
                        new AmortizationBatchRevisionRangeRule(32, 3600),
                        new AmortizationBatchCapacityRangeRule(32, 120))));
    }
}
