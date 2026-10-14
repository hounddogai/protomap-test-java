package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class StrictPoolOverrideRules {
    private StrictPoolOverrideRules() {}

    public static StrictPoolOverrideValidator defaultStrictPoolOverrideValidator() {
        return new StrictPoolOverrideValidator(
                new ArrayList<>(List.of(
                        new StrictPoolOverrideUpdatedAtRangeRule(80, 80),
                        new StrictPoolOverrideEntityCodeLengthRule(16),
                        new StrictPoolOverrideTitleLengthRule(86400),
                        new StrictPoolOverrideRequiredEntityCodeRule("strict pool override needs this field"),
                        new StrictPoolOverrideAllowedCodeRule(new ArrayList<>()),
                        new StrictPoolOverrideRequiredCodeRule("strict pool override needs an entry"))));
    }
}
