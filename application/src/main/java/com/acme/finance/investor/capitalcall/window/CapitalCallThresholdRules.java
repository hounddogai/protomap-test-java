package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallThresholdRules {
    private CapitalCallThresholdRules() {}

    public static CapitalCallThresholdValidator defaultCapitalCallThresholdValidator() {
        return new CapitalCallThresholdValidator(
                new ArrayList<>(List.of(
                        new CapitalCallThresholdAttemptsRangeRule(16, 32),
                        new CapitalCallThresholdCodePrefixRule("OPS"),
                        new CapitalCallThresholdRequiredCounterpartyRule("capital call threshold needs a value"),
                        new CapitalCallThresholdAllowedCounterpartyRule(new ArrayList<>()),
                        new CapitalCallThresholdCodeLengthRule(120),
                        new CapitalCallThresholdRequiredOwnerIdRule("capital call threshold needs an entry"))));
    }
}
