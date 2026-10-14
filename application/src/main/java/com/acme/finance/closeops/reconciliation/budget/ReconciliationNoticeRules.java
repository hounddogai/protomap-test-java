package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationNoticeRules {
    private ReconciliationNoticeRules() {}

    public static ReconciliationNoticeValidator defaultReconciliationNoticeValidator() {
        return new ReconciliationNoticeValidator(
                new ArrayList<>(List.of(
                        new ReconciliationNoticeThresholdRangeRule(9.9, 4506.9),
                        new ReconciliationNoticeFxRateRangeRule(9.8, 773.0),
                        new ReconciliationNoticeOwnerIdLengthRule(1000))));
    }
}
