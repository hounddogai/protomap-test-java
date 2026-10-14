package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public final class CovenantEntryRules {
    private CovenantEntryRules() {}

    public static CovenantEntryValidator defaultCovenantEntryValidator() {
        return new CovenantEntryValidator(
                new ArrayList<>(List.of(
                        new CovenantEntryCodePrefixRule("X"),
                        new CovenantEntryMinimumRangeRule(7.5, 3666.4),
                        new CovenantEntryRequiredCodeRule("covenant entry needs a value"),
                        new CovenantEntryAllowedLabelRule(new ArrayList<>()),
                        new CovenantEntryCodeLengthRule(255))));
    }
}
