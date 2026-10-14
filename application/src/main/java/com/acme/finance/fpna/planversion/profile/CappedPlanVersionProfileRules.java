package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public final class CappedPlanVersionProfileRules {
    private CappedPlanVersionProfileRules() {}

    public static CappedPlanVersionProfileValidator defaultCappedPlanVersionProfileValidator() {
        return new CappedPlanVersionProfileValidator(
                new ArrayList<>(List.of(
                        new CappedPlanVersionProfileCodePrefixRule("OPS"),
                        new CappedPlanVersionProfileRequiredLabelRule("capped plan version profile needs a value"),
                        new CappedPlanVersionProfileRequiredFiscalPeriodRule("capped plan version profile needs this field"),
                        new CappedPlanVersionProfileLabelLengthRule(3600),
                        new CappedPlanVersionProfileAllowedLabelRule(new ArrayList<>()))));
    }
}
