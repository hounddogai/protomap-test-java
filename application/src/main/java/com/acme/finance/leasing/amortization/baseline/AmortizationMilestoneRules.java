package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationMilestoneRules {
    private AmortizationMilestoneRules() {}

    public static AmortizationMilestoneValidator defaultAmortizationMilestoneValidator() {
        return new AmortizationMilestoneValidator(
                new ArrayList<>(List.of(
                        new AmortizationMilestoneQuantityRangeRule(80, 255),
                        new AmortizationMilestoneRequiredLabelRule("amortization milestone needs a value"),
                        new AmortizationMilestoneRequiredCategoryRule("amortization milestone needs this field"),
                        new AmortizationMilestoneCodePrefixRule("Q"),
                        new AmortizationMilestoneUpdatedAtRangeRule(32, 80))));
    }
}
