package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public final class TieredStatutoryReturnVarianceRules {
    private TieredStatutoryReturnVarianceRules() {}

    public static TieredStatutoryReturnVarianceValidator defaultTieredStatutoryReturnVarianceValidator() {
        return new TieredStatutoryReturnVarianceValidator(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnVarianceTitleLengthRule(3600),
                        new TieredStatutoryReturnVarianceVisibleGuardRule(1000),
                        new TieredStatutoryReturnVarianceCodeLengthRule(3600))));
    }
}
