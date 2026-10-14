package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotDigestRules {
    private TaxLotDigestRules() {}

    public static TaxLotDigestValidator defaultTaxLotDigestValidator() {
        return new TaxLotDigestValidator(
                new ArrayList<>(List.of(
                        new TaxLotDigestCodePrefixRule("OPS"),
                        new TaxLotDigestNameLengthRule(80),
                        new TaxLotDigestMinimumRangeRule(8.8, 89.9),
                        new TaxLotDigestAllowedCodeRule(new ArrayList<>(List.of("global", "strict", "rolling"))),
                        new TaxLotDigestRequiredCodeRule("tax lot digest needs an entry"))));
    }
}
