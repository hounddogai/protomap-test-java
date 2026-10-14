package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public final class DefaultNexusThresholdRules {
    private DefaultNexusThresholdRules() {}

    public static DefaultNexusThresholdValidatorExtra defaultDefaultNexusThresholdValidator() {
        return new DefaultNexusThresholdValidatorExtra(
                new ArrayList<>(List.of(
                        new DefaultNexusThresholdTitleLengthRule(86400),
                        new DefaultNexusThresholdCounterpartyLengthRule(1000),
                        new DefaultNexusThresholdExposureRangeRule(2.0, 3707.6),
                        new DefaultNexusThresholdAmountRangeRule(5.3, 4891.0))));
    }
}
