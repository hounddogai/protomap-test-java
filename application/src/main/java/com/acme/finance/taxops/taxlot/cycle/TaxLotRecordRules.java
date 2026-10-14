package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotRecordRules {
    private TaxLotRecordRules() {}

    public static TaxLotRecordValidator defaultTaxLotRecordValidator() {
        return new TaxLotRecordValidator(
                new ArrayList<>(List.of(
                        new TaxLotRecordAllowedNameRule(new ArrayList<>(List.of("scheduled", "seasonal", "rolling"))),
                        new TaxLotRecordRequiredCodeRule("tax lot record needs this field"),
                        new TaxLotRecordDiscountRangeRule(5.2, 3790.4))));
    }
}
