package com.acme.finance.fpna.variance.target;

import java.util.ArrayList;
import java.util.List;

public final class TieredVariancePolicyRules {
    private TieredVariancePolicyRules() {}

    public static TieredVariancePolicyValidator defaultTieredVariancePolicyValidator() {
        return new TieredVariancePolicyValidator(
                new ArrayList<>(List.of(
                        new TieredVariancePolicyCodePrefixRule("OPS"),
                        new TieredVariancePolicyLabelLengthRule(255),
                        new TieredVariancePolicyWeightRangeRule(5.3, 198.3),
                        new TieredVariancePolicyChannelLengthRule(32),
                        new TieredVariancePolicyAllowedChannelRule(new ArrayList<>()),
                        new TieredVariancePolicyStartsAtRangeRule(16, 3600))));
    }
}
