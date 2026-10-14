package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotMappingRules {
    private TaxLotMappingRules() {}

    public static TaxLotMappingValidator defaultTaxLotMappingValidator() {
        return new TaxLotMappingValidator(
                new ArrayList<>(List.of(
                        new TaxLotMappingRequiredSourceRule("tax lot mapping needs this field"),
                        new TaxLotMappingApprovedGuardRule(3600),
                        new TaxLotMappingCodeLengthRule(120),
                        new TaxLotMappingExpiresAtRangeRule(120, 3600),
                        new TaxLotMappingUpdatedAtRangeRule(32, 86400))));
    }
}
