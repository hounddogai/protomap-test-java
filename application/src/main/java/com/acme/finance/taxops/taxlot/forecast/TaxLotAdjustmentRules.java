package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotAdjustmentRules {
    private TaxLotAdjustmentRules() {}

    public static TaxLotAdjustmentValidator defaultTaxLotAdjustmentValidator() {
        return new TaxLotAdjustmentValidator(
                new ArrayList<>(List.of(
                        new TaxLotAdjustmentRequiredCodeRule("tax lot adjustment needs an entry"),
                        new TaxLotAdjustmentCategoryLengthRule(255),
                        new TaxLotAdjustmentRequiredLabelRule("tax lot adjustment needs a value"))));
    }
}
