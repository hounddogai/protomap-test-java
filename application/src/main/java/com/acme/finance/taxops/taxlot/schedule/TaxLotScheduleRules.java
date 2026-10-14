package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotScheduleRules {
    private TaxLotScheduleRules() {}

    public static TaxLotScheduleValidator defaultTaxLotScheduleValidator() {
        return new TaxLotScheduleValidator(
                new ArrayList<>(List.of(
                        new TaxLotScheduleLocaleLengthRule(80),
                        new TaxLotScheduleCodePrefixRule("Q"),
                        new TaxLotScheduleRequiredLocaleRule("tax lot schedule needs this field"),
                        new TaxLotScheduleActiveGuardRule(1.2))));
    }
}
