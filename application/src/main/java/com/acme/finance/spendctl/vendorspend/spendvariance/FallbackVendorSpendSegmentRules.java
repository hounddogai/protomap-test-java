package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public final class FallbackVendorSpendSegmentRules {
    private FallbackVendorSpendSegmentRules() {}

    public static FallbackVendorSpendSegmentValidator defaultFallbackVendorSpendSegmentValidator() {
        return new FallbackVendorSpendSegmentValidator(
                new ArrayList<>(List.of(
                        new FallbackVendorSpendSegmentFxRateRangeRule(1.2, 2622.8),
                        new FallbackVendorSpendSegmentRequiredCodeRule("fallback vendor spend segment needs a value"),
                        new FallbackVendorSpendSegmentLabelLengthRule(120),
                        new FallbackVendorSpendSegmentCodeLengthRule(255),
                        new FallbackVendorSpendSegmentCurrencyLengthRule(64),
                        new FallbackVendorSpendSegmentRequiredCurrencyRule("fallback vendor spend segment needs a value"))));
    }
}
