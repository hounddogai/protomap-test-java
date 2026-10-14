package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public final class GlobalApprovalChainPreferenceRules {
    private GlobalApprovalChainPreferenceRules() {}

    public static GlobalApprovalChainPreferenceValidator defaultGlobalApprovalChainPreferenceValidator() {
        return new GlobalApprovalChainPreferenceValidator(
                new ArrayList<>(List.of(
                        new GlobalApprovalChainPreferenceCodeLengthRule(120),
                        new GlobalApprovalChainPreferenceVersionRangeRule(16, 86400),
                        new GlobalApprovalChainPreferenceRequiredOwnerIdRule(
                                "global approval chain preference needs this field"),
                        new GlobalApprovalChainPreferenceNameLengthRule(32),
                        new GlobalApprovalChainPreferenceRequiredCountryRule(
                                "global approval chain preference needs this field"),
                        new GlobalApprovalChainPreferenceOwnerIdLengthRule(255))));
    }
}
