package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotSlotRules {
    private TaxLotSlotRules() {}

    public static TaxLotSlotValidator defaultTaxLotSlotValidator() {
        return new TaxLotSlotValidator(
                new ArrayList<>(List.of(
                        new TaxLotSlotRequiredTitleRule("tax lot slot needs this field"),
                        new TaxLotSlotCodePrefixRule("REF"),
                        new TaxLotSlotRateRangeRule(0.9, 310.9),
                        new TaxLotSlotPrincipalRangeRule(2.7, 1413.4),
                        new TaxLotSlotTitleLengthRule(64),
                        new TaxLotSlotCostRangeRule(3.5, 3132.9))));
    }
}
