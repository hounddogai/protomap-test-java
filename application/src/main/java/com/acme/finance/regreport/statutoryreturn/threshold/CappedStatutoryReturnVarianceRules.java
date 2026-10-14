package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public final class CappedStatutoryReturnVarianceRules {
    private CappedStatutoryReturnVarianceRules() {}

    public static CappedStatutoryReturnVarianceValidator defaultCappedStatutoryReturnVarianceValidator() {
        return new CappedStatutoryReturnVarianceValidator(
                new ArrayList<>(List.of(
                        new CappedStatutoryReturnVarianceRequiredLabelRule("capped statutory return variance needs an entry"),
                        new CappedStatutoryReturnVarianceRequiredExternalRefRule(
                                "capped statutory return variance needs a value"),
                        new CappedStatutoryReturnVarianceLabelLengthRule(120))));
    }
}
