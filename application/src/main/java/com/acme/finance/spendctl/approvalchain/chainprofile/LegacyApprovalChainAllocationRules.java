package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.ArrayList;
import java.util.List;

public final class LegacyApprovalChainAllocationRules {
    private LegacyApprovalChainAllocationRules() {}

    public static LegacyApprovalChainAllocationValidator defaultLegacyApprovalChainAllocationValidator() {
        return new LegacyApprovalChainAllocationValidator(
                new ArrayList<>(List.of(
                        new LegacyApprovalChainAllocationRequiredExternalRefRule(
                                "legacy approval chain allocation needs a value"),
                        new LegacyApprovalChainAllocationPinnedGuardRule(120),
                        new LegacyApprovalChainAllocationVersionRangeRule(32, 32))));
    }
}
