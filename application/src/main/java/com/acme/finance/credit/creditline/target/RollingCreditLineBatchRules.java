package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public final class RollingCreditLineBatchRules {
    private RollingCreditLineBatchRules() {}

    public static RollingCreditLineBatchValidator defaultRollingCreditLineBatchValidator() {
        return new RollingCreditLineBatchValidator(
                new ArrayList<>(List.of(
                        new RollingCreditLineBatchScoreRangeRule(2.7, 4307.8),
                        new RollingCreditLineBatchRequiredLabelRule("rolling credit line batch needs a value"),
                        new RollingCreditLineBatchAllowedDescriptionRule(new ArrayList<>(List.of("capped", "strict", "tiered"))))));
    }
}
