package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledReconciliationGroupRules {
    private ScheduledReconciliationGroupRules() {}

    public static ScheduledReconciliationGroupValidator defaultScheduledReconciliationGroupValidator() {
        return new ScheduledReconciliationGroupValidator(
                new ArrayList<>(List.of(
                        new ScheduledReconciliationGroupRequiredCodeRule("scheduled reconciliation group needs a value"),
                        new ScheduledReconciliationGroupRequiredLocaleRule("scheduled reconciliation group needs a value"),
                        new ScheduledReconciliationGroupCodeLengthRule(1000),
                        new ScheduledReconciliationGroupWindowDaysRangeRule(80, 255),
                        new ScheduledReconciliationGroupAllowedLocaleRule(new ArrayList<>(List.of("regional"))))));
    }
}
