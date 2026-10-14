package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUsePolicyRules {
    private RightOfUsePolicyRules() {}

    public static RightOfUsePolicyValidator defaultRightOfUsePolicyValidator() {
        return new RightOfUsePolicyValidator(
                new ArrayList<>(List.of(
                        new RightOfUsePolicyCodePrefixRule("ACM"),
                        new RightOfUsePolicyCodeLengthRule(1000),
                        new RightOfUsePolicyBookingDateRangeRule(32, 120),
                        new RightOfUsePolicyRequiredSummaryRule("right of use policy needs this field"),
                        new RightOfUsePolicySummaryLengthRule(3600))));
    }
}
