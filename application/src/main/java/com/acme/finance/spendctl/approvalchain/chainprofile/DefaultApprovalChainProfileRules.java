package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public final class DefaultApprovalChainProfileRules {
    private DefaultApprovalChainProfileRules() {}

    public static DefaultApprovalChainProfileValidator defaultDefaultApprovalChainProfileValidator() {
        return new DefaultApprovalChainProfileValidator(
                new ArrayList<>(List.of(
                        new DefaultApprovalChainProfileGraceDaysRangeRule(32, 86400),
                        new DefaultApprovalChainProfileExpiresAtRangeRule(16, 255),
                        new DefaultApprovalChainProfileLabelLengthRule(1000),
                        new DefaultApprovalChainProfileCodePrefixRule("X"),
                        new DefaultApprovalChainProfileCountryLengthRule(32),
                        new DefaultApprovalChainProfileAllowedLabelRule(new ArrayList<>(List.of("legacy", "tiered"))))));
    }
}
