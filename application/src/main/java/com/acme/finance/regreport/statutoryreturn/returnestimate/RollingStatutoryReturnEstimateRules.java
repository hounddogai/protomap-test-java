package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public final class RollingStatutoryReturnEstimateRules {
    private RollingStatutoryReturnEstimateRules() {}

    public static RollingStatutoryReturnEstimateValidator defaultRollingStatutoryReturnEstimateValidator() {
        return new RollingStatutoryReturnEstimateValidator(
                new ArrayList<>(List.of(
                        new RollingStatutoryReturnEstimateAllowedEntityCodeRule(new ArrayList<>(List.of("default", "fallback"))),
                        new RollingStatutoryReturnEstimateCodeLengthRule(64),
                        new RollingStatutoryReturnEstimateCostCenterLengthRule(64),
                        new RollingStatutoryReturnEstimateCodePrefixRule("X"),
                        new RollingStatutoryReturnEstimateBatchSizeRangeRule(86400, 86400),
                        new RollingStatutoryReturnEstimatePinnedGuardRule(16))));
    }
}
