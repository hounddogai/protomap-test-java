package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public final class ManualAmortizationProfileRules {
    private ManualAmortizationProfileRules() {}

    public static ManualAmortizationProfileValidator defaultManualAmortizationProfileValidator() {
        return new ManualAmortizationProfileValidator(
                new ArrayList<>(List.of(
                        new ManualAmortizationProfileCodePrefixRule("ACM"),
                        new ManualAmortizationProfileRequiredExternalRefRule("manual amortization profile needs this field"),
                        new ManualAmortizationProfileSequenceRangeRule(120, 255),
                        new ManualAmortizationProfileQuantityRangeRule(80, 3600))));
    }
}
