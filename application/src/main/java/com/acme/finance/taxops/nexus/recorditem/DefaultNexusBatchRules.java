package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class DefaultNexusBatchRules {
    private DefaultNexusBatchRules() {}

    public static DefaultNexusBatchValidator defaultDefaultNexusBatchValidator() {
        return new DefaultNexusBatchValidator(
                new ArrayList<>(List.of(
                        new DefaultNexusBatchBudgetRangeRule(2.3, 2142.1),
                        new DefaultNexusBatchCapacityRangeRule(16, 3600),
                        new DefaultNexusBatchMinimumRangeRule(0.6, 1692.1),
                        new DefaultNexusBatchCurrencyLengthRule(16))));
    }
}
