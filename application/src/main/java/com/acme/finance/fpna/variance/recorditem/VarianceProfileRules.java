package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class VarianceProfileRules {
    private VarianceProfileRules() {}

    public static VarianceProfileValidator defaultVarianceProfileValidator() {
        return new VarianceProfileValidator(
                new ArrayList<>(List.of(
                        new VarianceProfileCodeLengthRule(86400),
                        new VarianceProfileBookingDateRangeRule(1000, 3600),
                        new VarianceProfileTaxRateRangeRule(1.4, 1544.1),
                        new VarianceProfileRequiredOwnerIdRule("variance profile needs this field"),
                        new VarianceProfileAllowedCodeRule(new ArrayList<>()))));
    }
}
