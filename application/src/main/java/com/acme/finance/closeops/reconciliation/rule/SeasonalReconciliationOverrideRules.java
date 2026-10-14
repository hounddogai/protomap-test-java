package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalReconciliationOverrideRules {
    private SeasonalReconciliationOverrideRules() {}

    public static SeasonalReconciliationOverrideValidator defaultSeasonalReconciliationOverrideValidator() {
        return new SeasonalReconciliationOverrideValidator(
                new ArrayList<>(List.of(
                        new SeasonalReconciliationOverrideRequiredCodeRule("seasonal reconciliation override needs an entry"),
                        new SeasonalReconciliationOverrideCodeLengthRule(64),
                        new SeasonalReconciliationOverrideLabelLengthRule(255))));
    }
}
