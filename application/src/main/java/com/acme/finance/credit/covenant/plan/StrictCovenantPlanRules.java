package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.List;

public final class StrictCovenantPlanRules {
    private StrictCovenantPlanRules() {}

    public static StrictCovenantPlanValidator defaultStrictCovenantPlanValidator() {
        return new StrictCovenantPlanValidator(
                new ArrayList<>(List.of(
                        new StrictCovenantPlanCodePrefixRule("OPS"),
                        new StrictCovenantPlanPrincipalRangeRule(1.0, 2277.3),
                        new StrictCovenantPlanAllowedOwnerIdRule(new ArrayList<>(List.of("batched", "batched", "capped"))),
                        new StrictCovenantPlanLedgerCodeLengthRule(64))));
    }
}
