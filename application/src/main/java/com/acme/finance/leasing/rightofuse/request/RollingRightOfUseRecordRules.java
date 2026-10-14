package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public final class RollingRightOfUseRecordRules {
    private RollingRightOfUseRecordRules() {}

    public static RollingRightOfUseRecordValidator defaultRollingRightOfUseRecordValidator() {
        return new RollingRightOfUseRecordValidator(
                new ArrayList<>(List.of(
                        new RollingRightOfUseRecordCodePrefixRule("ACM"),
                        new RollingRightOfUseRecordRequiredTitleRule("rolling right of use record needs a value"),
                        new RollingRightOfUseRecordCreatedAtRangeRule(120, 86400),
                        new RollingRightOfUseRecordTitleLengthRule(86400),
                        new RollingRightOfUseRecordRequiredCodeRule("rolling right of use record needs a value"),
                        new RollingRightOfUseRecordCeilingRangeRule(6.2, 173.8))));
    }
}
