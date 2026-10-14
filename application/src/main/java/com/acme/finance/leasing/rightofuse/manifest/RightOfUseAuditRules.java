package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseAuditRules {
    private RightOfUseAuditRules() {}

    public static RightOfUseAuditValidator defaultRightOfUseAuditValidator() {
        return new RightOfUseAuditValidator(
                new ArrayList<>(List.of(
                        new RightOfUseAuditTagsLimitRule(16, new ArrayList<>(List.of("default", "manual", "manual"))),
                        new RightOfUseAuditVisibleGuardRule(120),
                        new RightOfUseAuditRequiredCodeRule("right of use audit needs a value"),
                        new RightOfUseAuditCodeLengthRule(3600),
                        new RightOfUseAuditAttemptsRangeRule(16, 32))));
    }
}
