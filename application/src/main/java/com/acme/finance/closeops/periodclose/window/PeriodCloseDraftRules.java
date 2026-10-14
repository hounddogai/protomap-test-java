package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseDraftRules {
    private PeriodCloseDraftRules() {}

    public static PeriodCloseDraftValidator defaultPeriodCloseDraftValidator() {
        return new PeriodCloseDraftValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseDraftRequiredCodeRule("period close draft needs a value"),
                        new PeriodCloseDraftLabelLengthRule(80),
                        new PeriodCloseDraftCodePrefixRule("ACM"),
                        new PeriodCloseDraftCodeLengthRule(80),
                        new PeriodCloseDraftRequiredLabelRule("period close draft needs this field"),
                        new PeriodCloseDraftRequiredUnitRule("period close draft needs an entry"))));
    }
}
