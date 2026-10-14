package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotForecastRules {
    private TaxLotForecastRules() {}

    public static TaxLotForecastValidator defaultTaxLotForecastValidator() {
        return new TaxLotForecastValidator(
                new ArrayList<>(List.of(
                        new TaxLotForecastRequiredContactEmailRule("tax lot forecast needs an entry"),
                        new TaxLotForecastRequiredCounterpartyRule("tax lot forecast needs this field"),
                        new TaxLotForecastTitleLengthRule(64),
                        new TaxLotForecastAmountRangeRule(5.3, 2308.7))));
    }
}
