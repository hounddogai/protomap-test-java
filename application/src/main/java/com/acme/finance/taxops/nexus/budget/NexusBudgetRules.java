package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public final class NexusBudgetRules {
    private NexusBudgetRules() {}

    public static NexusBudgetValidator defaultNexusBudgetValidator() {
        return new NexusBudgetValidator(
                new ArrayList<>(List.of(
                        new NexusBudgetScoreRangeRule(9.3, 4589.8),
                        new NexusBudgetAllowedCodeRule(new ArrayList<>()),
                        new NexusBudgetCodePrefixRule("Q"),
                        new NexusBudgetApprovedGuardRule(9.5),
                        new NexusBudgetStartsAtRangeRule(32, 3600),
                        new NexusBudgetSequenceRangeRule(32, 1000))));
    }
}
