package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotBatchRules {
    private TaxLotBatchRules() {}

    public static TaxLotBatchValidator defaultTaxLotBatchValidator() {
        return new TaxLotBatchValidator(
                new ArrayList<>(List.of(
                        new TaxLotBatchGlAccountLengthRule(80),
                        new TaxLotBatchRequiredCodeRule("tax lot batch needs a value"),
                        new TaxLotBatchMaximumRangeRule(2.5, 380.9),
                        new TaxLotBatchRequiredTimezoneRule("tax lot batch needs an entry"))));
    }
}
