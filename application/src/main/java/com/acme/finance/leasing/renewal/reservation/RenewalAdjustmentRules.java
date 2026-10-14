package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class RenewalAdjustmentRules {
    private RenewalAdjustmentRules() {}

    public static RenewalAdjustmentValidator defaultRenewalAdjustmentValidator() {
        return new RenewalAdjustmentValidator(
                new ArrayList<>(List.of(
                        new RenewalAdjustmentAllowedCountryRule(new ArrayList<>()),
                        new RenewalAdjustmentCountryLengthRule(3600),
                        new RenewalAdjustmentWeightRangeRule(8.5, 3051.5),
                        new RenewalAdjustmentRequiredChannelRule("renewal adjustment needs a value"),
                        new RenewalAdjustmentDiscountRangeRule(4.0, 1012.6),
                        new RenewalAdjustmentChannelLengthRule(32))));
    }
}
