package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxLotVarianceRules {
    private DefaultTaxLotVarianceRules() {}

    public static DefaultTaxLotVarianceValidator defaultDefaultTaxLotVarianceValidator() {
        return new DefaultTaxLotVarianceValidator(
                new ArrayList<>(List.of(
                        new DefaultTaxLotVarianceRequiredGlAccountRule("default tax lot variance needs an entry"),
                        new DefaultTaxLotVarianceRequiredCodeRule("default tax lot variance needs an entry"),
                        new DefaultTaxLotVarianceLocaleLengthRule(1000),
                        new DefaultTaxLotVarianceRequiredLabelRule("default tax lot variance needs this field"))));
    }
}
