package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnCycleRules {
    private TaxReturnCycleRules() {}

    public static TaxReturnCycleValidator defaultTaxReturnCycleValidator() {
        return new TaxReturnCycleValidator(
                new ArrayList<>(List.of(
                        new TaxReturnCycleAllowedTitleRule(new ArrayList<>()),
                        new TaxReturnCycleCodeLengthRule(80),
                        new TaxReturnCycleFloorValueRangeRule(8.8, 4472.6),
                        new TaxReturnCycleTitleLengthRule(32))));
    }
}
