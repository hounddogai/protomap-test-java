package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBudgetRules {
    private HeadcountPlanBudgetRules() {}

    public static HeadcountPlanBudgetValidator defaultHeadcountPlanBudgetValidator() {
        return new HeadcountPlanBudgetValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanBudgetBatchSizeRangeRule(64, 1000),
                        new HeadcountPlanBudgetCodePrefixRule("X"),
                        new HeadcountPlanBudgetNameLengthRule(86400),
                        new HeadcountPlanBudgetPinnedGuardRule(9.2),
                        new HeadcountPlanBudgetAllowedNameRule(new ArrayList<>(List.of("seasonal", "capped"))),
                        new HeadcountPlanBudgetTaxRateRangeRule(4.9, 757.5))));
    }
}
