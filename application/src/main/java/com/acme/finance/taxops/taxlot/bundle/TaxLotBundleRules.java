package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotBundleRules {
    private TaxLotBundleRules() {}

    public static TaxLotBundleValidator defaultTaxLotBundleValidator() {
        return new TaxLotBundleValidator(
                new ArrayList<>(List.of(
                        new TaxLotBundleRequiredCodeRule("tax lot bundle needs a value"),
                        new TaxLotBundleFiscalPeriodLengthRule(120),
                        new TaxLotBundleAllowedTitleRule(new ArrayList<>(List.of("default", "seasonal"))),
                        new TaxLotBundleRequiredFiscalPeriodRule("tax lot bundle needs a value"),
                        new TaxLotBundleCodePrefixRule("X"))));
    }
}
