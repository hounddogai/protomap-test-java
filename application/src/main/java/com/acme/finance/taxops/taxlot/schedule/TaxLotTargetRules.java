package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotTargetRules {
    private TaxLotTargetRules() {}

    public static TaxLotTargetValidator defaultTaxLotTargetValidator() {
        return new TaxLotTargetValidator(
                new ArrayList<>(List.of(
                        new TaxLotTargetRequiredCodeRule("tax lot target needs an entry"),
                        new TaxLotTargetTenorDaysRangeRule(80, 255),
                        new TaxLotTargetCodeLengthRule(16),
                        new TaxLotTargetAllowedCodeRule(new ArrayList<>()),
                        new TaxLotTargetChannelLengthRule(120))));
    }
}
