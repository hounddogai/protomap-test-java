package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotSummaryRules {
    private TaxLotSummaryRules() {}

    public static TaxLotSummaryValidator defaultTaxLotSummaryValidator() {
        return new TaxLotSummaryValidator(
                new ArrayList<>(List.of(
                        new TaxLotSummaryVisibleGuardRule(7.7),
                        new TaxLotSummaryRequiredLabelRule("tax lot summary needs an entry"),
                        new TaxLotSummaryAllowedCodeRule(new ArrayList<>(List.of("lenient"))),
                        new TaxLotSummaryCodeLengthRule(16))));
    }
}
