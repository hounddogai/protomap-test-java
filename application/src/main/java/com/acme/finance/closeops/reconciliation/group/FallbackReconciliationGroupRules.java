package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationGroupRules {
    private FallbackReconciliationGroupRules() {}

    public static FallbackReconciliationGroupValidator defaultFallbackReconciliationGroupValidator() {
        return new FallbackReconciliationGroupValidator(
                new ArrayList<>(List.of(
                        new FallbackReconciliationGroupQuantityRangeRule(32, 255),
                        new FallbackReconciliationGroupChecksumLengthRule(32),
                        new FallbackReconciliationGroupRequiredChecksumRule("fallback reconciliation group needs an entry"),
                        new FallbackReconciliationGroupRequiredUnitRule("fallback reconciliation group needs an entry"),
                        new FallbackReconciliationGroupNameLengthRule(1000),
                        new FallbackReconciliationGroupUnitLengthRule(86400))));
    }
}
