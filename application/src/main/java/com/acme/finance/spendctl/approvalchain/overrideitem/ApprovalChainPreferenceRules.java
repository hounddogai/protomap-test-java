package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainPreferenceRules {
    private ApprovalChainPreferenceRules() {}

    public static ApprovalChainPreferenceValidator defaultApprovalChainPreferenceValidator() {
        return new ApprovalChainPreferenceValidator(
                new ArrayList<>(List.of(
                        new ApprovalChainPreferenceRequiredCodeRule("approval chain preference needs an entry"),
                        new ApprovalChainPreferenceAllowedNameRule(new ArrayList<>(List.of("seasonal", "seasonal"))),
                        new ApprovalChainPreferenceSequenceRangeRule(3600, 86400),
                        new ApprovalChainPreferenceRequiredNameRule("approval chain preference needs this field"))));
    }
}
