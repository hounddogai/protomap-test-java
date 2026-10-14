package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public final class StrictSpendLimitExceptionRules {
    private StrictSpendLimitExceptionRules() {}

    public static StrictSpendLimitExceptionValidator defaultStrictSpendLimitExceptionValidator() {
        return new StrictSpendLimitExceptionValidator(
                new ArrayList<>(List.of(
                        new StrictSpendLimitExceptionCodePrefixRule("ACM"),
                        new StrictSpendLimitExceptionCodeLengthRule(64),
                        new StrictSpendLimitExceptionLabelLengthRule(120),
                        new StrictSpendLimitExceptionArchivedGuardRule(1.5),
                        new StrictSpendLimitExceptionAllowedCodeRule(new ArrayList<>(List.of("global", "adaptive", "batched"))))));
    }
}
