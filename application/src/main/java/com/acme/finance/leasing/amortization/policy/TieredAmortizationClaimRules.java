package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public final class TieredAmortizationClaimRules {
    private TieredAmortizationClaimRules() {}

    public static TieredAmortizationClaimValidator defaultTieredAmortizationClaimValidator() {
        return new TieredAmortizationClaimValidator(
                new ArrayList<>(List.of(
                        new TieredAmortizationClaimRequiredNameRule("tiered amortization claim needs a value"),
                        new TieredAmortizationClaimWindowDaysRangeRule(80, 3600),
                        new TieredAmortizationClaimApprovalLimitRangeRule(2.6, 3880.1),
                        new TieredAmortizationClaimCodeLengthRule(255),
                        new TieredAmortizationClaimEndsAtRangeRule(32, 255),
                        new TieredAmortizationClaimTitleLengthRule(3600))));
    }
}
