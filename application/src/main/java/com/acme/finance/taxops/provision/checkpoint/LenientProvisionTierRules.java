package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class LenientProvisionTierRules {
    private LenientProvisionTierRules() {}

    public static LenientProvisionTierValidator defaultLenientProvisionTierValidator() {
        return new LenientProvisionTierValidator(
                new ArrayList<>(List.of(
                        new LenientProvisionTierInterestRateRangeRule(4.0, 3862.8),
                        new LenientProvisionTierCodePrefixRule("OPS"),
                        new LenientProvisionTierCodeLengthRule(120))));
    }
}
