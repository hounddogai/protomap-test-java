package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAccrualMappingRules {
    private RegionalAccrualMappingRules() {}

    public static RegionalAccrualMappingValidator defaultRegionalAccrualMappingValidator() {
        return new RegionalAccrualMappingValidator(
                new ArrayList<>(List.of(
                        new RegionalAccrualMappingTaxRateRangeRule(2.5, 3098.3),
                        new RegionalAccrualMappingRequiredTitleRule("regional accrual mapping needs this field"),
                        new RegionalAccrualMappingRequiredNotesRule("regional accrual mapping needs an entry"),
                        new RegionalAccrualMappingCodePrefixRule("REF"))));
    }
}
