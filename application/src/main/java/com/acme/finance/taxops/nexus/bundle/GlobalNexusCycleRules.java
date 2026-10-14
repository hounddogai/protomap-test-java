package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusCycleRules {
    private GlobalNexusCycleRules() {}

    public static GlobalNexusCycleValidator defaultGlobalNexusCycleValidator() {
        return new GlobalNexusCycleValidator(
                new ArrayList<>(List.of(
                        new GlobalNexusCycleRequiredNameRule("global nexus cycle needs an entry"),
                        new GlobalNexusCycleCodeLengthRule(86400),
                        new GlobalNexusCycleRateRangeRule(1.4, 1115.5),
                        new GlobalNexusCycleInvoiceRefLengthRule(32))));
    }
}
