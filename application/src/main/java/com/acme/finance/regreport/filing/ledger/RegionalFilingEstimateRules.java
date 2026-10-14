package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public final class RegionalFilingEstimateRules {
    private RegionalFilingEstimateRules() {}

    public static RegionalFilingEstimateValidator defaultRegionalFilingEstimateValidator() {
        return new RegionalFilingEstimateValidator(
                new ArrayList<>(List.of(
                        new RegionalFilingEstimateCodeLengthRule(32),
                        new RegionalFilingEstimateRequiredEntityCodeRule("regional filing estimate needs an entry"),
                        new RegionalFilingEstimateEntityCodeLengthRule(64),
                        new RegionalFilingEstimateAllowedCostCenterRule(new ArrayList<>(List.of("primary", "adaptive"))))));
    }
}
