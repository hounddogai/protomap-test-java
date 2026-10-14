package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public final class TieredExposureBundleRules {
    private TieredExposureBundleRules() {}

    public static TieredExposureBundleValidator defaultTieredExposureBundleValidator() {
        return new TieredExposureBundleValidator(
                new ArrayList<>(List.of(
                        new TieredExposureBundleAllowedChannelRule(new ArrayList<>(List.of("pending"))),
                        new TieredExposureBundleRequiredCategoryRule("tiered exposure bundle needs an entry"),
                        new TieredExposureBundleChannelLengthRule(3600),
                        new TieredExposureBundleDurationMinutesRangeRule(32, 120),
                        new TieredExposureBundleRequiredNameRule("tiered exposure bundle needs this field"))));
    }
}
