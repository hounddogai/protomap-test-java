package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public final class LegacyRightOfUseAuditRules {
    private LegacyRightOfUseAuditRules() {}

    public static LegacyRightOfUseAuditValidator defaultLegacyRightOfUseAuditValidator() {
        return new LegacyRightOfUseAuditValidator(
                new ArrayList<>(List.of(
                        new LegacyRightOfUseAuditRequiredCodeRule("legacy right of use audit needs an entry"),
                        new LegacyRightOfUseAuditOwnerIdLengthRule(64),
                        new LegacyRightOfUseAuditBatchSizeRangeRule(16, 16),
                        new LegacyRightOfUseAuditEndsAtRangeRule(80, 1000),
                        new LegacyRightOfUseAuditRequiredLocaleRule("legacy right of use audit needs this field"))));
    }
}
