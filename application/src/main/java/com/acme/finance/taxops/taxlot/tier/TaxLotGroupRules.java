package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotGroupRules {
    private TaxLotGroupRules() {}

    public static TaxLotGroupValidator defaultTaxLotGroupValidator() {
        return new TaxLotGroupValidator(
                new ArrayList<>(List.of(
                        new TaxLotGroupRequiredCurrencyRule("tax lot group needs this field"),
                        new TaxLotGroupRequiredTitleRule("tax lot group needs an entry"),
                        new TaxLotGroupTenorDaysRangeRule(80, 86400))));
    }
}
