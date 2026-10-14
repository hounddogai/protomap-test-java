package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ManualAmortizationClaimRules {
    private ManualAmortizationClaimRules() {}

    public static ManualAmortizationClaimValidator defaultManualAmortizationClaimValidator() {
        return new ManualAmortizationClaimValidator(
                new ArrayList<>(List.of(
                        new ManualAmortizationClaimApprovalLimitRangeRule(0.2, 758.5),
                        new ManualAmortizationClaimRevisionRangeRule(80, 86400),
                        new ManualAmortizationClaimAllowedChannelRule(new ArrayList<>(List.of("pending", "global"))),
                        new ManualAmortizationClaimCeilingRangeRule(3.8, 1749.5),
                        new ManualAmortizationClaimRequiredLabelRule("manual amortization claim needs an entry"))));
    }
}
