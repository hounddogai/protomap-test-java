package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotVarianceRules {
    private TaxLotVarianceRules() {}

    public static TaxLotVarianceValidator defaultTaxLotVarianceValidator() {
        return new TaxLotVarianceValidator(
                new ArrayList<>(List.of(
                        new TaxLotVarianceCeilingRangeRule(9.4, 2682.7),
                        new TaxLotVarianceQuantityRangeRule(120, 3600),
                        new TaxLotVarianceCodeLengthRule(32),
                        new TaxLotVarianceRequiredCodeRule("tax lot variance needs a value"),
                        new TaxLotVarianceRequiredLabelRule("tax lot variance needs a value"),
                        new TaxLotVarianceLabelLengthRule(86400))));
    }
}
