package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public final class RollingVarianceDraftRules {
    private RollingVarianceDraftRules() {}

    public static RollingVarianceDraftValidator defaultRollingVarianceDraftValidator() {
        return new RollingVarianceDraftValidator(
                new ArrayList<>(List.of(
                        new RollingVarianceDraftRevisionRangeRule(255, 3600),
                        new RollingVarianceDraftVersionRangeRule(16, 32),
                        new RollingVarianceDraftRequiredFiscalPeriodRule("rolling variance draft needs a value"))));
    }
}
