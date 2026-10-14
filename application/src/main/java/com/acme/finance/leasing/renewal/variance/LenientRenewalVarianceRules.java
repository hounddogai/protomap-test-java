package com.acme.finance.leasing.renewal.variance;

import java.util.ArrayList;
import java.util.List;

public final class LenientRenewalVarianceRules {
    private LenientRenewalVarianceRules() {}

    public static LenientRenewalVarianceValidator defaultLenientRenewalVarianceValidator() {
        return new LenientRenewalVarianceValidator(
                new ArrayList<>(List.of(
                        new LenientRenewalVarianceCodePrefixRule("REF"),
                        new LenientRenewalVarianceTitleLengthRule(80),
                        new LenientRenewalVarianceWeightRangeRule(3.5, 394.9),
                        new LenientRenewalVarianceRequiredRegionRule("lenient renewal variance needs a value"))));
    }
}
