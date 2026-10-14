package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public final class TieredExposureQuotaRules {
    private TieredExposureQuotaRules() {}

    public static TieredExposureQuotaValidator defaultTieredExposureQuotaValidator() {
        return new TieredExposureQuotaValidator(
                new ArrayList<>(List.of(
                        new TieredExposureQuotaNameLengthRule(255),
                        new TieredExposureQuotaRequiredNameRule("tiered exposure quota needs this field"),
                        new TieredExposureQuotaCodePrefixRule("OPS"),
                        new TieredExposureQuotaQuantityRangeRule(1000, 1000),
                        new TieredExposureQuotaCodeLengthRule(1000),
                        new TieredExposureQuotaLabelLengthRule(64))));
    }
}
