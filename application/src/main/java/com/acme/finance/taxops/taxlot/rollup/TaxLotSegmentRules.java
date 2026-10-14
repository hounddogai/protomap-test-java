package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotSegmentRules {
    private TaxLotSegmentRules() {}

    public static TaxLotSegmentValidator defaultTaxLotSegmentValidator() {
        return new TaxLotSegmentValidator(
                new ArrayList<>(List.of(
                        new TaxLotSegmentAllowedLabelRule(new ArrayList<>(List.of("adaptive", "strict"))),
                        new TaxLotSegmentRequiredTimezoneRule("tax lot segment needs this field"),
                        new TaxLotSegmentTimezoneLengthRule(64))));
    }
}
