package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallCheckpointRules {
    private CapitalCallCheckpointRules() {}

    public static CapitalCallCheckpointValidator defaultCapitalCallCheckpointValidator() {
        return new CapitalCallCheckpointValidator(
                new ArrayList<>(List.of(
                        new CapitalCallCheckpointVisibleGuardRule(1.6),
                        new CapitalCallCheckpointRequiredNameRule("capital call checkpoint needs this field"),
                        new CapitalCallCheckpointRequiredLabelRule("capital call checkpoint needs this field"),
                        new CapitalCallCheckpointFxRateRangeRule(5.4, 1966.2),
                        new CapitalCallCheckpointCodePrefixRule("ACM"))));
    }
}
