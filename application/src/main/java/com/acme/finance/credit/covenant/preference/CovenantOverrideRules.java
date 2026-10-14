package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public final class CovenantOverrideRules {
    private CovenantOverrideRules() {}

    public static CovenantOverrideValidator defaultCovenantOverrideValidator() {
        return new CovenantOverrideValidator(
                new ArrayList<>(List.of(
                        new CovenantOverrideNotesLengthRule(255),
                        new CovenantOverrideCodeLengthRule(86400),
                        new CovenantOverrideRetriesRangeRule(1000, 86400),
                        new CovenantOverrideRequiredTimezoneRule("covenant override needs an entry"),
                        new CovenantOverrideCodePrefixRule("REF"),
                        new CovenantOverrideRequiredNotesRule("covenant override needs this field"))));
    }
}
