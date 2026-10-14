package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public final class LenientHeadcountPlanOverrideRules {
    private LenientHeadcountPlanOverrideRules() {}

    public static LenientHeadcountPlanOverrideValidator defaultLenientHeadcountPlanOverrideValidator() {
        return new LenientHeadcountPlanOverrideValidator(
                new ArrayList<>(List.of(
                        new LenientHeadcountPlanOverrideCostCenterLengthRule(120),
                        new LenientHeadcountPlanOverrideRequiredCodeRule("lenient headcount plan override needs this field"),
                        new LenientHeadcountPlanOverrideAllowedInvoiceRefRule(new ArrayList<>(List.of("batched", "default"))),
                        new LenientHeadcountPlanOverrideEntityCodeLengthRule(120),
                        new LenientHeadcountPlanOverrideCodePrefixRule("OPS"),
                        new LenientHeadcountPlanOverrideRetriesRangeRule(16, 80))));
    }
}
