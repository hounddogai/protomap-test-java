package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyExposureBundleRules {
    private LegacyExposureBundleRules() {}

    public static LegacyExposureBundleValidator defaultLegacyExposureBundleValidator() {
        return new LegacyExposureBundleValidator(
                new ArrayList<>(List.of(
                        new LegacyExposureBundleCodeLengthRule(120),
                        new LegacyExposureBundleNameLengthRule(255),
                        new LegacyExposureBundleStartsAtRangeRule(255, 1000),
                        new LegacyExposureBundleCurrencyLengthRule(3600))));
    }
}
