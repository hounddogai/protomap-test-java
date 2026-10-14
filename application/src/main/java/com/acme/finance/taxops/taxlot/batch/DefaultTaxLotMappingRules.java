package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxLotMappingRules {
    private DefaultTaxLotMappingRules() {}

    public static DefaultTaxLotMappingValidator defaultDefaultTaxLotMappingValidator() {
        return new DefaultTaxLotMappingValidator(
                new ArrayList<>(List.of(
                        new DefaultTaxLotMappingRateRangeRule(5.4, 3438.2),
                        new DefaultTaxLotMappingCodeLengthRule(86400),
                        new DefaultTaxLotMappingCodePrefixRule("REF"),
                        new DefaultTaxLotMappingRequiredCodeRule("default tax lot mapping needs this field"),
                        new DefaultTaxLotMappingBudgetRangeRule(8.2, 3778.9),
                        new DefaultTaxLotMappingActiveGuardRule(6.9))));
    }
}
