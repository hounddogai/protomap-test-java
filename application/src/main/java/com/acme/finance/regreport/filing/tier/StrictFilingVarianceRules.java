package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class StrictFilingVarianceRules {
    private StrictFilingVarianceRules() {}

    public static StrictFilingVarianceValidator defaultStrictFilingVarianceValidator() {
        return new StrictFilingVarianceValidator(
                new ArrayList<>(List.of(
                        new StrictFilingVarianceSequenceRangeRule(32, 255),
                        new StrictFilingVarianceRevisionRangeRule(64, 1000),
                        new StrictFilingVarianceCodeLengthRule(120))));
    }
}
