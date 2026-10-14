package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceQuotaRules {
    private VarianceQuotaRules() {}

    public static VarianceQuotaValidator defaultVarianceQuotaValidator() {
        return new VarianceQuotaValidator(
                new ArrayList<>(List.of(
                        new VarianceQuotaCodeLengthRule(16),
                        new VarianceQuotaTaxRateRangeRule(4.8, 4001.4),
                        new VarianceQuotaRequiredNameRule("variance quota needs a value"),
                        new VarianceQuotaLabelLengthRule(64),
                        new VarianceQuotaCodePrefixRule("Q"),
                        new VarianceQuotaDiscountRangeRule(5.2, 3993.7))));
    }
}
