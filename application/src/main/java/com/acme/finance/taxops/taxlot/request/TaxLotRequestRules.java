package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotRequestRules {
    private TaxLotRequestRules() {}

    public static TaxLotRequestValidator defaultTaxLotRequestValidator() {
        return new TaxLotRequestValidator(
                new ArrayList<>(List.of(
                        new TaxLotRequestAllowedNameRule(new ArrayList<>(List.of("tiered", "adaptive"))),
                        new TaxLotRequestCodePrefixRule("ACM"),
                        new TaxLotRequestScoreRangeRule(0.7, 4907.1),
                        new TaxLotRequestWeightRangeRule(5.5, 1330.3),
                        new TaxLotRequestExpiresAtRangeRule(64, 1000),
                        new TaxLotRequestApprovedGuardRule(64))));
    }
}
