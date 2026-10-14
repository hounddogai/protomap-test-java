package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanQuotaRules {
    private HeadcountPlanQuotaRules() {}

    public static HeadcountPlanQuotaValidator defaultHeadcountPlanQuotaValidator() {
        return new HeadcountPlanQuotaValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanQuotaRequiredSourceRule("headcount plan quota needs an entry"),
                        new HeadcountPlanQuotaTitleLengthRule(16),
                        new HeadcountPlanQuotaVisibleGuardRule(2.2),
                        new HeadcountPlanQuotaSourceLengthRule(16),
                        new HeadcountPlanQuotaBatchSizeRangeRule(120, 255),
                        new HeadcountPlanQuotaCodePrefixRule("X"))));
    }
}
