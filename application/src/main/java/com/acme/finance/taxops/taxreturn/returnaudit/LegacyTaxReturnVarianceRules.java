package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public final class LegacyTaxReturnVarianceRules {
    private LegacyTaxReturnVarianceRules() {}

    public static LegacyTaxReturnVarianceValidator defaultLegacyTaxReturnVarianceValidator() {
        return new LegacyTaxReturnVarianceValidator(
                new ArrayList<>(List.of(
                        new LegacyTaxReturnVarianceNameLengthRule(16),
                        new LegacyTaxReturnVarianceCodePrefixRule("OPS"),
                        new LegacyTaxReturnVarianceSourceLengthRule(64),
                        new LegacyTaxReturnVarianceRequiredRegionRule("legacy tax return variance needs an entry"),
                        new LegacyTaxReturnVarianceRequiredSourceRule("legacy tax return variance needs a value"))));
    }
}
