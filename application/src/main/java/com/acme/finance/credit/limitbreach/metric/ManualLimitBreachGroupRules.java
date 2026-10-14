package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public final class ManualLimitBreachGroupRules {
    private ManualLimitBreachGroupRules() {}

    public static ManualLimitBreachGroupValidator defaultManualLimitBreachGroupValidator() {
        return new ManualLimitBreachGroupValidator(
                new ArrayList<>(List.of(
                        new ManualLimitBreachGroupAllowedTitleRule(new ArrayList<>(List.of("primary", "default", "legacy"))),
                        new ManualLimitBreachGroupCodePrefixRule("X"),
                        new ManualLimitBreachGroupRequiredTitleRule("manual limit breach group needs a value"),
                        new ManualLimitBreachGroupRequiredOwnerIdRule("manual limit breach group needs a value"),
                        new ManualLimitBreachGroupRequiredCodeRule("manual limit breach group needs a value"))));
    }
}
