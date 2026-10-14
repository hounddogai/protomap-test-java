package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotRollupRules {
    private TaxLotRollupRules() {}

    public static TaxLotRollupValidator defaultTaxLotRollupValidator() {
        return new TaxLotRollupValidator(
                new ArrayList<>(List.of(
                        new TaxLotRollupNameLengthRule(32),
                        new TaxLotRollupCodeLengthRule(80),
                        new TaxLotRollupLabelLengthRule(86400),
                        new TaxLotRollupTaxRateRangeRule(8.1, 4976.5),
                        new TaxLotRollupAllowedLabelRule(new ArrayList<>(List.of("global"))))));
    }
}
