package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public final class CappedPlanVersionItemRules {
    private CappedPlanVersionItemRules() {}

    public static CappedPlanVersionItemValidator defaultCappedPlanVersionItemValidator() {
        return new CappedPlanVersionItemValidator(
                new ArrayList<>(List.of(
                        new CappedPlanVersionItemPrincipalRangeRule(6.3, 4238.1),
                        new CappedPlanVersionItemRequiredLabelRule("capped plan version item needs an entry"),
                        new CappedPlanVersionItemCodePrefixRule("ACM"))));
    }
}
