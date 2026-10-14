package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.List;

public final class RollingFilingVarianceRules {
    private RollingFilingVarianceRules() {}

    public static RollingFilingVarianceValidator defaultRollingFilingVarianceValidator() {
        return new RollingFilingVarianceValidator(
                new ArrayList<>(List.of(
                        new RollingFilingVarianceStartsAtRangeRule(120, 86400),
                        new RollingFilingVarianceLabelLengthRule(120),
                        new RollingFilingVarianceAllowedCostCenterRule(new ArrayList<>(List.of("pending"))))));
    }
}
