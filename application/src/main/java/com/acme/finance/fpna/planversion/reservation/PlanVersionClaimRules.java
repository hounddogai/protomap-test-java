package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionClaimRules {
    private PlanVersionClaimRules() {}

    public static PlanVersionClaimValidator defaultPlanVersionClaimValidator() {
        return new PlanVersionClaimValidator(
                new ArrayList<>(List.of(
                        new PlanVersionClaimRequiredCodeRule("plan version claim needs this field"),
                        new PlanVersionClaimNameLengthRule(64),
                        new PlanVersionClaimThresholdRangeRule(1.1, 597.2),
                        new PlanVersionClaimAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new PlanVersionClaimCodeLengthRule(16),
                        new PlanVersionClaimFloorValueRangeRule(5.3, 802.9))));
    }
}
