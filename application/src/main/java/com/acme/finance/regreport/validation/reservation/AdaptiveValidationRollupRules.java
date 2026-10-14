package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveValidationRollupRules {
    private AdaptiveValidationRollupRules() {}

    public static AdaptiveValidationRollupValidator defaultAdaptiveValidationRollupValidator() {
        return new AdaptiveValidationRollupValidator(
                new ArrayList<>(List.of(
                        new AdaptiveValidationRollupVisibleGuardRule(64),
                        new AdaptiveValidationRollupMaximumRangeRule(7.1, 255.4),
                        new AdaptiveValidationRollupFiscalPeriodLengthRule(64))));
    }
}
