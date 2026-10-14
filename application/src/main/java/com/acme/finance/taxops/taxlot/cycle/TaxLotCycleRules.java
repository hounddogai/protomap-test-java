package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotCycleRules {
    private TaxLotCycleRules() {}

    public static TaxLotCycleValidator defaultTaxLotCycleValidator() {
        return new TaxLotCycleValidator(
                new ArrayList<>(List.of(
                        new TaxLotCycleRequiredCodeRule("tax lot cycle needs a value"),
                        new TaxLotCycleVisibleGuardRule(8.6),
                        new TaxLotCycleRateRangeRule(3.4, 567.2))));
    }
}
