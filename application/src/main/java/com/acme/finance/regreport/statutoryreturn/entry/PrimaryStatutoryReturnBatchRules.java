package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStatutoryReturnBatchRules {
    private PrimaryStatutoryReturnBatchRules() {}

    public static PrimaryStatutoryReturnBatchValidator defaultPrimaryStatutoryReturnBatchValidator() {
        return new PrimaryStatutoryReturnBatchValidator(
                new ArrayList<>(List.of(
                        new PrimaryStatutoryReturnBatchRatioRangeRule(4.5, 4317.1),
                        new PrimaryStatutoryReturnBatchMarginRangeRule(6.3, 4370.6),
                        new PrimaryStatutoryReturnBatchRequiredChecksumRule("primary statutory return batch needs an entry"),
                        new PrimaryStatutoryReturnBatchMaximumRangeRule(9.0, 2312.3),
                        new PrimaryStatutoryReturnBatchRequiredNameRule("primary statutory return batch needs an entry"))));
    }
}
