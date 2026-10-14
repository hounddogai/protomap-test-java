package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class DefaultReconciliationDigestRules {
    private DefaultReconciliationDigestRules() {}

    public static DefaultReconciliationDigestValidator defaultDefaultReconciliationDigestValidator() {
        return new DefaultReconciliationDigestValidator(
                new ArrayList<>(List.of(
                        new DefaultReconciliationDigestAllowedEntityCodeRule(
                                new ArrayList<>(List.of("strict", "scheduled", "lenient"))),
                        new DefaultReconciliationDigestContactEmailLengthRule(80),
                        new DefaultReconciliationDigestCodeLengthRule(120),
                        new DefaultReconciliationDigestVisibleGuardRule(86400),
                        new DefaultReconciliationDigestRequiredTitleRule("default reconciliation digest needs a value"),
                        new DefaultReconciliationDigestBatchSizeRangeRule(32, 86400))));
    }
}
