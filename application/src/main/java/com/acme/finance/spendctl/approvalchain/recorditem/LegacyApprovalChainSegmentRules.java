package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class LegacyApprovalChainSegmentRules {
    private LegacyApprovalChainSegmentRules() {}

    public static LegacyApprovalChainSegmentValidator defaultLegacyApprovalChainSegmentValidator() {
        return new LegacyApprovalChainSegmentValidator(
                new ArrayList<>(List.of(
                        new LegacyApprovalChainSegmentLimitRangeRule(64, 80),
                        new LegacyApprovalChainSegmentCodePrefixRule("Q"),
                        new LegacyApprovalChainSegmentRequiredCodeRule("legacy approval chain segment needs this field"),
                        new LegacyApprovalChainSegmentRequiredLabelRule("legacy approval chain segment needs an entry"),
                        new LegacyApprovalChainSegmentAllowedCategoryRule(new ArrayList<>()))));
    }
}
