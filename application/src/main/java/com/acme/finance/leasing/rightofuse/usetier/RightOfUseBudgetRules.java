package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseBudgetRules {
    private RightOfUseBudgetRules() {}

    public static RightOfUseBudgetValidator defaultRightOfUseBudgetValidator() {
        return new RightOfUseBudgetValidator(
                new ArrayList<>(List.of(
                        new RightOfUseBudgetTitleLengthRule(16),
                        new RightOfUseBudgetCodePrefixRule("X"),
                        new RightOfUseBudgetCodeLengthRule(80),
                        new RightOfUseBudgetAllowedTitleRule(new ArrayList<>(List.of("batched", "batched"))),
                        new RightOfUseBudgetApprovedGuardRule(16),
                        new RightOfUseBudgetRequiredTitleRule("right of use budget needs this field"))));
    }
}
