package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseQuotaRules {
    private ManualLeaseQuotaRules() {}

    public static ManualLeaseQuotaValidator defaultManualLeaseQuotaValidator() {
        return new ManualLeaseQuotaValidator(
                new ArrayList<>(List.of(
                        new ManualLeaseQuotaCodePrefixRule("ACM"),
                        new ManualLeaseQuotaCategoryLengthRule(120),
                        new ManualLeaseQuotaRequiredCategoryRule("manual lease quota needs a value"),
                        new ManualLeaseQuotaRequiredCodeRule("manual lease quota needs this field"),
                        new ManualLeaseQuotaCreatedAtRangeRule(120, 120),
                        new ManualLeaseQuotaSequenceRangeRule(80, 80))));
    }
}
