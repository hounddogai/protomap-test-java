package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public final class LenientApprovalChainSlotRules {
    private LenientApprovalChainSlotRules() {}

    public static LenientApprovalChainSlotValidator defaultLenientApprovalChainSlotValidator() {
        return new LenientApprovalChainSlotValidator(
                new ArrayList<>(List.of(
                        new LenientApprovalChainSlotWindowDaysRangeRule(120, 3600),
                        new LenientApprovalChainSlotCountryLengthRule(16),
                        new LenientApprovalChainSlotTagsLimitRule(86400, new ArrayList<>(List.of("batched"))),
                        new LenientApprovalChainSlotCodePrefixRule("Q"))));
    }
}
