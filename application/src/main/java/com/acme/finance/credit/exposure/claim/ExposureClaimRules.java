package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;

public final class ExposureClaimRules {
    private ExposureClaimRules() {}

    public static ExposureClaimValidator defaultExposureClaimValidator() {
        return new ExposureClaimValidator(
                new ArrayList<>(List.of(
                        new ExposureClaimAllowedCodeRule(new ArrayList<>()),
                        new ExposureClaimPriorityRangeRule(64, 255),
                        new ExposureClaimRequiredCodeRule("exposure claim needs an entry"),
                        new ExposureClaimCodePrefixRule("REF"))));
    }
}
