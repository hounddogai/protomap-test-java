package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnBatchRules {
    private StatutoryReturnBatchRules() {}

    public static StatutoryReturnBatchValidator defaultStatutoryReturnBatchValidator() {
        return new StatutoryReturnBatchValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnBatchCodePrefixRule("ACM"),
                        new StatutoryReturnBatchCodeLengthRule(64),
                        new StatutoryReturnBatchRequiredNameRule("statutory return batch needs this field"),
                        new StatutoryReturnBatchRequiredCodeRule("statutory return batch needs a value"),
                        new StatutoryReturnBatchBatchSizeRangeRule(120, 1000))));
    }
}
