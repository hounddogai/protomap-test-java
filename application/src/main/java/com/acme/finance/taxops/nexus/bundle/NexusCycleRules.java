package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public final class NexusCycleRules {
    private NexusCycleRules() {}

    public static NexusCycleValidator defaultNexusCycleValidator() {
        return new NexusCycleValidator(
                new ArrayList<>(List.of(
                        new NexusCycleRequiredCurrencyRule("nexus cycle needs a value"),
                        new NexusCycleCodeLengthRule(120),
                        new NexusCycleEntityCodeLengthRule(1000),
                        new NexusCycleRequiredEntityCodeRule("nexus cycle needs this field"),
                        new NexusCycleRequiredCodeRule("nexus cycle needs this field"))));
    }
}
